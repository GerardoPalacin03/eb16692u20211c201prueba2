package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform.EnergyFromResourceAssembler;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform.RestDateTimeFormat;

/**
 * Assembler to convert a {@link CreateChargingSessionResource} to a {@link CreateChargingSessionCommand}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class CreateChargingSessionCommandFromResourceAssembler {
    /**
     * Converts a CreateChargingSessionResource to a CreateChargingSessionCommand, building the value objects
     * from the primitive fields of the resource.
     *
     * @param resource the {@link CreateChargingSessionResource} to convert
     * @return the {@link CreateChargingSessionCommand} that results from the conversion
     * @throws IllegalArgumentException if the energy or the date and time are not valid.
     */
    public static CreateChargingSessionCommand toCommandFromResource(CreateChargingSessionResource resource) {
        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                EnergyFromResourceAssembler.toEnergyFromResource(resource.requestedEnergy()),
                RestDateTimeFormat.parse(resource.requestedAt()));
    }
}
