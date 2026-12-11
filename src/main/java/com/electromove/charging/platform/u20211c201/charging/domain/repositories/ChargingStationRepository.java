package com.electromove.charging.platform.u20211c201.charging.domain.repositories;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Charging station repository port.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingStationRepository {
    /**
     * Finds a station by its identifier.
     *
     * @param id the station id
     * @return the station, if found
     */
    Optional<ChargingStation> findById(Long id);

    /**
     * Finds all the stations ordered by id.
     *
     * @return the stations
     */
    List<ChargingStation> findAll();

    /**
     * Saves a station. When the station already exists it is saved with the version that was originally read,
     * so a concurrent update is detected as an optimistic locking failure.
     *
     * @param station the station to save
     * @return the saved station
     */
    ChargingStation save(ChargingStation station);

    /**
     * Counts the stored stations.
     *
     * @return the number of stations
     */
    long count();
}
