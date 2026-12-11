package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data repository for charging station persistence entities.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public interface ChargingStationPersistenceRepository extends JpaRepository<ChargingStationPersistenceEntity, Long> {
    /**
     * Finds all the stations ordered by id.
     *
     * @return the stations ordered by ascending id
     */
    List<ChargingStationPersistenceEntity> findAllByOrderByIdAsc();
}
