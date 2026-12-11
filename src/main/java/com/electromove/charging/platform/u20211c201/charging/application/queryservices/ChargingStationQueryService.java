package com.electromove.charging.platform.u20211c201.charging.application.queryservices;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u20211c201.charging.domain.model.queries.GetAllChargingStationsQuery;

import java.util.List;

/**
 * Application service contract for queries over the ChargingStation aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingStationQueryService {
    /**
     * Handles the query that gets all the stations.
     *
     * @param query the query
     * @return the stations ordered by id
     * @see GetAllChargingStationsQuery
     */
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
