package com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates;

import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u20211c201.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u20211c201.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * ChargingSession aggregate root.
 *
 * <p>Represents the reservation of energy that a vehicle makes on a charging station. A new session
 * always starts as {@link SessionStatus#PENDING}. The aggregate is independent from
 * {@link ChargingStation}: it only keeps the identifier of the station. Persistence and auditing
 * concerns live in the infrastructure layer.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {
    /**
     * The unique identifier of the session.
     */
    private Long id;

    /**
     * The station the energy is reserved on.
     */
    private Long stationId;

    /**
     * The plate of the vehicle.
     */
    private String vehiclePlate;

    /**
     * The energy requested. It is always greater than zero.
     */
    private Energy requestedEnergy;

    /**
     * The status of the session.
     */
    private SessionStatus sessionStatus;

    /**
     * The date and time of the request.
     */
    private LocalDateTime requestedAt;

    /**
     * Protected default constructor used by {@link #reconstitute}.
     */
    protected ChargingSession() {
    }

    /**
     * Creates a new pending charging session.
     *
     * @param command the {@link CreateChargingSessionCommand} with the session data.
     * @param now     the current date and time in the platform time zone, used to validate the request date.
     * @throws IllegalArgumentException if the energy is not greater than zero or the request date is after {@code now}.
     */
    public ChargingSession(CreateChargingSessionCommand command, LocalDateTime now) {
        if (!command.requestedEnergy().isPositive()) {
            throw new IllegalArgumentException("Requested energy must be greater than zero");
        }
        if (command.requestedAt().isAfter(now)) {
            throw new IllegalArgumentException("Requested date and time cannot be after the current date and time");
        }
        this.stationId = command.stationId();
        this.vehiclePlate = command.vehiclePlate();
        this.requestedEnergy = command.requestedEnergy();
        this.sessionStatus = SessionStatus.PENDING;
        this.requestedAt = command.requestedAt();
    }

    /**
     * Reconstitutes an existing session from persistence state.
     *
     * @param id              the unique identifier.
     * @param stationId       the station id.
     * @param vehiclePlate    the vehicle plate.
     * @param requestedEnergy the requested energy.
     * @param sessionStatus   the session status.
     * @param requestedAt     the request date and time.
     * @return the reconstituted {@link ChargingSession} instance.
     */
    public static ChargingSession reconstitute(
            Long id,
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        var session = new ChargingSession();
        session.id = id;
        session.stationId = stationId;
        session.vehiclePlate = vehiclePlate;
        session.requestedEnergy = requestedEnergy;
        session.sessionStatus = sessionStatus;
        session.requestedAt = requestedAt;
        return session;
    }

    /**
     * Signals that this session has just been persisted and has its generated id.
     *
     * <p>Called by the repository adapter after the id is assigned and before the transaction commits.
     * Registers a {@link ChargingSessionCreatedEvent} so the station can reserve the energy.</p>
     */
    public void onCreated() {
        registerDomainEvent(ChargingSessionCreatedEvent.from(this));
    }
}
