package com.electromove.charging.platform.u20211c201.charging.application.queryservices;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.charging.domain.model.queries.GetChargingSessionByIdQuery;

import java.util.Optional;

/**
 * Application service contract for queries over the ChargingSession aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingSessionQueryService {
    /**
     * Handles the query that gets a session by its identifier.
     *
     * @param query the query
     * @return the session, if found
     * @see GetChargingSessionByIdQuery
     */
    Optional<ChargingSession> handle(GetChargingSessionByIdQuery query);
}
