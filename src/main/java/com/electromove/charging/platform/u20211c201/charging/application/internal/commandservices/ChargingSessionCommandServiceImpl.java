package com.electromove.charging.platform.u20211c201.charging.application.internal.commandservices;

import com.electromove.charging.platform.u20211c201.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u20211c201.charging.application.internal.assemblers.ApplicationErrorFromReservationRejectionAssembler;
import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationErrorException;
import com.electromove.charging.platform.u20211c201.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Application service that executes charging session commands.
 *
 * <p>The whole registration runs in one transaction controlled with a {@link TransactionTemplate}. The session is
 * saved, the {@code ChargingSessionCreatedEvent} is handled synchronously inside that same transaction
 * (it discounts the energy and occupies the connector of the station) and the transaction is committed
 * only when everything succeeded. Because the failures are returned as a {@link Result} instead of an exception,
 * the transaction is explicitly marked as rollback-only when the result is a failure.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
@Slf4j
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
    private final ChargingSessionRepository chargingSessionRepository;
    private final ChargingStationRepository chargingStationRepository;
    private final TransactionTemplate transactionTemplate;
    private final Clock clock;

    /**
     * Constructor.
     *
     * @param chargingSessionRepository the {@link ChargingSessionRepository} instance
     * @param chargingStationRepository the {@link ChargingStationRepository} instance
     * @param transactionTemplate       the {@link TransactionTemplate} that controls the transaction
     * @param clock                     the {@link Clock} in the platform time zone
     */
    public ChargingSessionCommandServiceImpl(
            ChargingSessionRepository chargingSessionRepository,
            ChargingStationRepository chargingStationRepository,
            TransactionTemplate transactionTemplate,
            Clock clock) {
        this.chargingSessionRepository = chargingSessionRepository;
        this.chargingStationRepository = chargingStationRepository;
        this.transactionTemplate = transactionTemplate;
        this.clock = clock;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateChargingSessionCommand command) {
        try {
            var result = transactionTemplate.execute(status -> {
                var registration = register(command);
                if (registration.isFailure()) {
                    status.setRollbackOnly();
                }
                return registration;
            });
            return Objects.requireNonNull(result);
        } catch (OptimisticLockingFailureException e) {
            // The conflict was detected while the transaction was being committed. Nothing was persisted.
            return Result.failure(concurrencyConflict());
        } catch (RuntimeException e) {
            log.error("Unexpected error while registering a charging session", e);
            return Result.failure(ApplicationError.unexpected("create-charging-session", e.getMessage()));
        }
    }

    /**
     * Registers the session inside the transaction opened by {@link #handle(CreateChargingSessionCommand)}.
     * The validations follow this order: invalid data (400), unknown station (404), unavailable station (409),
     * different unit (422) and insufficient energy (422).
     */
    private Result<Long, ApplicationError> register(CreateChargingSessionCommand command) {
        var now = LocalDateTime.now(clock);
        if (command.requestedAt().isAfter(now)) {
            return Result.failure(ApplicationError.validationError("requestedAt", "{error.charging.requested-at-future}"));
        }
        ChargingSession session;
        try {
            session = new ChargingSession(command, now);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("charging-session", e.getMessage()));
        }

        var station = chargingStationRepository.findById(command.stationId()).orElse(null);
        if (station == null) {
            return Result.failure(ApplicationError.notFound("charging-station", command.stationId().toString()));
        }
        var rejection = station.validateReservationOf(command.requestedEnergy());
        if (rejection.isPresent()) {
            return Result.failure(
                    ApplicationErrorFromReservationRejectionAssembler.toApplicationErrorFromRejection(rejection.get()));
        }

        try {
            // Saving publishes ChargingSessionCreatedEvent, whose synchronous handler updates the station.
            var savedSession = chargingSessionRepository.save(session);
            return Result.success(savedSession.getId());
        } catch (ApplicationErrorException e) {
            return Result.failure(e.getError());
        } catch (OptimisticLockingFailureException e) {
            return Result.failure(concurrencyConflict());
        }
    }

    private ApplicationError concurrencyConflict() {
        return ApplicationError.conflict("concurrency", "{error.charging.concurrency-conflict}");
    }
}
