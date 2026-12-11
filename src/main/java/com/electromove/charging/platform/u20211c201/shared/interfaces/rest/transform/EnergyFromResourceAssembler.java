package com.electromove.charging.platform.u20211c201.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources.EnergyResource;

/**
 * Assembler to convert an {@link EnergyResource} to an {@link Energy}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class EnergyFromResourceAssembler {

    private EnergyFromResourceAssembler() {
    }

    /**
     * Converts an EnergyResource to an Energy.
     *
     * @param resource the {@link EnergyResource} to convert
     * @return the {@link Energy} that results from the conversion
     * @throws IllegalArgumentException if the unit is unknown or the amount does not respect the energy rules.
     */
    public static Energy toEnergyFromResource(EnergyResource resource) {
        return new Energy(resource.amount(), EnergyUnit.valueOf(resource.unit()));
    }
}
