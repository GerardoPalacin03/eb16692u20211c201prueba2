package com.electromove.charging.platform.u20211c201.shared.infrastructure.time.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

/**
 * Configures the {@link Clock} used by the application to validate dates and times.
 *
 * <p>Every temporal validation uses the {@code America/Lima} time zone. Exposing the clock as a bean
 * keeps the code deterministic and easy to replace when the time needs to be controlled.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Configuration
public class TimeConfiguration {
    /**
     * Time zone used by the platform for temporal validations.
     */
    public static final ZoneId PLATFORM_ZONE = ZoneId.of("America/Lima");

    /**
     * Creates the system clock in the platform time zone.
     *
     * @return the {@link Clock} bound to {@code America/Lima}
     */
    @Bean
    public Clock clock() {
        return Clock.system(PLATFORM_ZONE);
    }
}
