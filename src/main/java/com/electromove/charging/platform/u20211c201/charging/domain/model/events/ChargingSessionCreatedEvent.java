package com.electromove.charging.platform.u20211c201.charging.domain.model.events;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Domain event published when a charging session is registered, once its id is generated and
 * before the transaction is committed.
 *
 * @param stationId       the station the energy has to be reserved on
 * @param sessionId       the identifier of the registered session
 * @param requestedEnergy the energy requested by the session
 * @param requestedAt     the date and time of the request
 * @author Palacin Lazo Gerardo Valentin
 */
public record ChargingSessionCreatedEvent(
        Long stationId,
        Long sessionId,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {

    /**
     * Builds the event from a registered session.
     *
     * @param session the registered {@link ChargingSession}. Its id must already be generated.
     * @return the {@link ChargingSessionCreatedEvent}
     */
    public static ChargingSessionCreatedEvent from(ChargingSession session) {
        return new ChargingSessionCreatedEvent(
                session.getStationId(),
                session.getId(),
                session.getRequestedEnergy(),
                session.getRequestedAt());
    }
}
