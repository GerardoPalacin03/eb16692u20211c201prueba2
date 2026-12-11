package com.electromove.charging.platform.u20211c201.charging.domain.model.commands;

import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;
import java.util.regex.Pattern;

/**
 * Command to register a charging session.
 *
 * @param stationId       the station the energy is reserved on. Cannot be null and must be positive.
 * @param vehiclePlate    the plate of the vehicle: three uppercase letters followed by three digits, for example ABC123.
 * @param requestedEnergy the energy requested. Cannot be null.
 * @param requestedAt     the date and time of the request. Cannot be null.
 * @author Palacin Lazo Gerardo Valentin
 */
public record CreateChargingSessionCommand(
        Long stationId,
        String vehiclePlate,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {
    private static final Pattern VEHICLE_PLATE_PATTERN = Pattern.compile("^[A-Z]{3}[0-9]{3}$");

    /**
     * Compact constructor for {@link CreateChargingSessionCommand}.
     *
     * @throws IllegalArgumentException if any value is missing or does not respect its format.
     */
    public CreateChargingSessionCommand {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station id must be a positive number");
        }
        if (vehiclePlate == null || !VEHICLE_PLATE_PATTERN.matcher(vehiclePlate).matches()) {
            throw new IllegalArgumentException("Vehicle plate must have three uppercase letters and three digits");
        }
        if (requestedEnergy == null) {
            throw new IllegalArgumentException("Requested energy cannot be null");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested date and time cannot be null");
        }
    }
}
