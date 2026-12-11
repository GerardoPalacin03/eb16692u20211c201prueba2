package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for charging session persistence entities.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public interface ChargingSessionPersistenceRepository extends JpaRepository<ChargingSessionPersistenceEntity, Long> {
}
