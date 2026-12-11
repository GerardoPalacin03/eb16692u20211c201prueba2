package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;

/**
 * Static assembler between charging session domain and persistence representations.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class ChargingSessionPersistenceAssembler {

    private ChargingSessionPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the session aggregate.
     *
     * @param entity the {@link ChargingSessionPersistenceEntity} to convert
     * @return the reconstituted {@link ChargingSession}, or {@code null} when the entity is null
     */
    public static ChargingSession toDomainFromPersistence(ChargingSessionPersistenceEntity entity) {
        if (entity == null) return null;
        return ChargingSession.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                new Energy(entity.getRequestedEnergyAmount(), entity.getRequestedEnergyUnit()),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }

    /**
     * Converts the session aggregate to a persistence entity.
     *
     * @param session the {@link ChargingSession} to convert
     * @return the {@link ChargingSessionPersistenceEntity}, or {@code null} when the session is null
     */
    public static ChargingSessionPersistenceEntity toPersistenceFromDomain(ChargingSession session) {
        if (session == null) return null;
        var entity = new ChargingSessionPersistenceEntity();
        // Only set ID if the session already exists; for new sessions JPA generates it
        if (session.getId() != null) {
            entity.setId(session.getId());
        }
        entity.setStationId(session.getStationId());
        entity.setVehiclePlate(session.getVehiclePlate());
        entity.setRequestedEnergyAmount(session.getRequestedEnergy().amount());
        entity.setRequestedEnergyUnit(session.getRequestedEnergy().unit());
        entity.setSessionStatus(session.getSessionStatus());
        entity.setRequestedAt(session.getRequestedAt());
        return entity;
    }
}
