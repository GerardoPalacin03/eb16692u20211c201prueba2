package com.electromove.charging.platform.u20211c201;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the ElectroMove Charging Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@EnableJpaAuditing
@SpringBootApplication
public class Eb16692u20211c201prueba2Application {

    /**
     * Application entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Eb16692u20211c201prueba2Application.class, args);
    }

}