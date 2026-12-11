package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;

/**
 * Static assembler between charging station domain and persistence representations.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class ChargingStationPersistenceAssembler {

    private ChargingStationPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the station aggregate, keeping the version that was read.
     *
     * @param entity the {@link ChargingStationPersistenceEntity} to convert
     * @return the reconstituted {@link ChargingStation}, or {@code null} when the entity is null
     */
    public static ChargingStation toDomainFromPersistence(ChargingStationPersistenceEntity entity) {
        if (entity == null) return null;
        return ChargingStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergyAmount(), entity.getAvailableEnergyUnit()),
                entity.getActiveSessionId(),
                entity.getVersion());
    }

    /**
     * Converts the station aggregate to a persistence entity. The entity gets the version that the
     * aggregate carries, which is the one obtained in the original read. It is never replaced by a later
     * version, so JPA can detect that another transaction modified the station in the meantime.
     *
     * @param station the {@link ChargingStation} to convert
     * @return the {@link ChargingStationPersistenceEntity}, or {@code null} when the station is null
     */
    public static ChargingStationPersistenceEntity toPersistenceFromDomain(ChargingStation station) {
        if (station == null) return null;
        var entity = new ChargingStationPersistenceEntity();
        // Only set ID and version if the station already exists; for new stations JPA generates them
        if (station.getId() != null) {
            entity.setId(station.getId());
            entity.setVersion(station.getVersion());
        }
        entity.setStationCode(station.getStationCode());
        entity.setLocationCode(station.getLocationCode());
        entity.setAvailableEnergyAmount(station.getAvailableEnergy().amount());
        entity.setAvailableEnergyUnit(station.getAvailableEnergy().unit());
        entity.setActiveSessionId(station.getActiveSessionId());
        return entity;
    }
}
