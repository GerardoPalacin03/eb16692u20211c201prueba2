package com.electromove.charging.platform.u20211c201.charging.domain.repositories;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;

import java.util.Optional;

/**
 * Charging session repository port.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingSessionRepository {
    /**
     * Finds a session by its identifier.
     *
     * @param id the session id
     * @return the session, if found
     */
    Optional<ChargingSession> findById(Long id);

    /**
     * Saves a session. When the session is new, its generated id is obtained and the creation event is published
     * before returning, inside the current transaction.
     *
     * @param session the session to save
     * @return the saved session with its generated id
     */
    ChargingSession save(ChargingSession session);
}
