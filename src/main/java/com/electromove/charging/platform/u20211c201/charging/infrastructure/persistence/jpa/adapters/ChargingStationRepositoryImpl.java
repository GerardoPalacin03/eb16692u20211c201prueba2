package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.assemblers.ChargingStationPersistenceAssembler;
import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.repositories.ChargingStationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the charging station domain repository port with Spring Data JPA.
 *
 * <p>When a station is saved, the version that was obtained in the original read travels with the aggregate
 * and is used as it is. The adapter never reads the current version again to replace it, because that would hide
 * a concurrent modification and defeat optimistic locking. The change is flushed immediately so a conflict
 * is detected inside the current transaction.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Repository
public class ChargingStationRepositoryImpl implements ChargingStationRepository {

    private final ChargingStationPersistenceRepository chargingStationPersistenceRepository;

    /**
     * Constructor.
     *
     * @param chargingStationPersistenceRepository the Spring Data repository
     */
    public ChargingStationRepositoryImpl(ChargingStationPersistenceRepository chargingStationPersistenceRepository) {
        this.chargingStationPersistenceRepository = chargingStationPersistenceRepository;
    }

    @Override
    public Optional<ChargingStation> findById(Long id) {
        return chargingStationPersistenceRepository.findById(id)
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ChargingStation> findAll() {
        return chargingStationPersistenceRepository.findAllByOrderByIdAsc().stream()
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public ChargingStation save(ChargingStation station) {
        var entity = ChargingStationPersistenceAssembler.toPersistenceFromDomain(station);
        var saved = chargingStationPersistenceRepository.saveAndFlush(entity);
        return ChargingStationPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public long count() {
        return chargingStationPersistenceRepository.count();
    }
}
