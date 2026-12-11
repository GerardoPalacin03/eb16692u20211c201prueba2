package com.electromove.charging.platform.u20211c201.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u20211c201.charging.application.internal.assemblers.ApplicationErrorFromReservationRejectionAssembler;
import com.electromove.charging.platform.u20211c201.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationErrorException;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Synchronous handler of the {@link ChargingSessionCreatedEvent} domain event.
 *
 * <p>It runs on the same thread and inside the same transaction that registered the session, so the
 * session and the reservation of energy are committed or rolled back together. It must not be changed to an
 * asynchronous or after-commit listener.</p>
 *
 * <p>The handler is idempotent: when the session already occupies the station it finishes without changes.
 * Otherwise it revalidates the reservation, discounts the energy and assigns the active session using the
 * business methods of the station. When it cannot do it, it throws an {@link ApplicationErrorException}
 * that makes the use case roll the transaction back.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository chargingStationRepository;

    /**
     * Constructor.
     *
     * @param chargingStationRepository the {@link ChargingStationRepository} instance
     */
    public ChargingSessionCreatedEventHandler(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    /**
     * Reserves the energy of the created session on its station.
     *
     * @param event the {@link ChargingSessionCreatedEvent} published when the session was saved
     * @throws ApplicationErrorException if the station does not exist, cannot reserve the energy, or was
     *                                   modified by another transaction while it was being updated
     */
    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        var station = chargingStationRepository.findById(event.stationId())
                .orElseThrow(() -> new ApplicationErrorException(
                        ApplicationError.notFound("charging-station", event.stationId().toString())));
        if (station.hasProcessedSession(event.sessionId())) {
            return;
        }
        station.validateReservationOf(event.requestedEnergy()).ifPresent(rejection -> {
            throw new ApplicationErrorException(
                    ApplicationErrorFromReservationRejectionAssembler.toApplicationErrorFromRejection(rejection));
        });
        station.reserve(event.sessionId(), event.requestedEnergy());
        chargingStationRepository.save(station);
    }
}
