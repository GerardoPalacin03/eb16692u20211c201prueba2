package com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources.EnergyResource;

/**
 * Assembler to convert an {@link Energy} to an {@link EnergyResource}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class EnergyResourceFromEnergyAssembler {

    private EnergyResourceFromEnergyAssembler() {
    }

    /**
     * Converts an Energy to an EnergyResource.
     *
     * @param energy the {@link Energy} to convert
     * @return the {@link EnergyResource} that results from the conversion
     */
    public static EnergyResource toResourceFromEnergy(Energy energy) {
        return new EnergyResource(energy.amount(), energy.unit().name());
    }
}
