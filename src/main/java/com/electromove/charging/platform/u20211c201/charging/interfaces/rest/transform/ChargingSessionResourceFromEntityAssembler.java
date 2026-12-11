package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform.EnergyResourceFromEnergyAssembler;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform.RestDateTimeFormat;

/**
 * Assembler to convert a {@link ChargingSession} to a {@link ChargingSessionResource}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class ChargingSessionResourceFromEntityAssembler {
    /**
     * Converts a ChargingSession to a ChargingSessionResource.
     *
     * @param entity the {@link ChargingSession} to convert
     * @return the {@link ChargingSessionResource} that results from the conversion
     */
    public static ChargingSessionResource toResourceFromEntity(ChargingSession entity) {
        return new ChargingSessionResource(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                EnergyResourceFromEnergyAssembler.toResourceFromEnergy(entity.getRequestedEnergy()),
                RestDateTimeFormat.format(entity.getRequestedAt()),
                entity.getSessionStatus().name());
    }
}
