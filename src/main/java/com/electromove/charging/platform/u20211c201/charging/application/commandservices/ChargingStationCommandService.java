package com.electromove.charging.platform.u20211c201.charging.application.commandservices;

import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.SeedChargingStationsCommand;

/**
 * Application service contract for commands over the ChargingStation aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingStationCommandService {
    /**
     * Handles the seeding of the initial stations. It does nothing when stations already exist.
     *
     * @param command the seed command
     * @see SeedChargingStationsCommand
     */
    void handle(SeedChargingStationsCommand command);
}
