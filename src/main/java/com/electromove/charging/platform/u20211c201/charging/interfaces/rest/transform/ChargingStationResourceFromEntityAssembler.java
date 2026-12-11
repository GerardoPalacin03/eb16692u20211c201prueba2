package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform.EnergyResourceFromEnergyAssembler;

/**
 * Assembler to convert a {@link ChargingStation} to a {@link ChargingStationResource}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class ChargingStationResourceFromEntityAssembler {
    /**
     * Converts a ChargingStation to a ChargingStationResource.
     *
     * @param entity the {@link ChargingStation} to convert
     * @return the {@link ChargingStationResource} that results from the conversion
     */
    public static ChargingStationResource toResourceFromEntity(ChargingStation entity) {
        return new ChargingStationResource(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                EnergyResourceFromEnergyAssembler.toResourceFromEnergy(entity.getAvailableEnergy()),
                entity.getActiveSessionId(),
                entity.getStationStatus().name());
    }
}
