package com.electromove.charging.platform.u20211c201.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u20211c201.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.SeedChargingStationsCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Application lifecycle handler that ensures the initial stations are seeded when the application is ready.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final ChargingStationCommandService chargingStationCommandService;

    /**
     * Constructor.
     *
     * @param chargingStationCommandService the {@link ChargingStationCommandService} instance
     */
    public ApplicationReadyEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Handles the Spring application-ready event and triggers the stations seeding verification.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        log.info("Starting to verify if charging stations seeding is needed for {} at {}", applicationName, currentTimestamp());
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
        log.info("Charging stations seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
