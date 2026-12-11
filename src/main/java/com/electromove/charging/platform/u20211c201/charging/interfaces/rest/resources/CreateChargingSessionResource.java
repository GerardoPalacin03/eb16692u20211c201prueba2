package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * Request payload for registering a charging session.
 *
 * @param stationId       the station to reserve energy on
 * @param vehiclePlate    the plate of the vehicle: three uppercase letters and three digits
 * @param requestedEnergy the energy requested. It must be greater than zero.
 * @param requestedAt     the date and time of the request, with the format yyyy-MM-dd HH:mm:ss
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "CreateChargingSessionRequest",
        description = "Request payload for registering a charging session that reserves energy on a station",
        example = "{\"stationId\": 1, \"vehiclePlate\": \"ABC123\", \"requestedEnergy\": {\"amount\": 25.00, \"unit\": \"KWH\"}, \"requestedAt\": \"2026-07-01 10:30:00\"}"
)
public record CreateChargingSessionResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Identifier of the charging station. It must be a positive number.", example = "1")
        Long stationId,

        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "^[A-Z]{3}[0-9]{3}$", message = "{validation.vehicle-plate}")
        @Schema(description = "Vehicle plate: three uppercase letters followed by three digits, without spaces or hyphens.", example = "ABC123")
        String vehiclePlate,

        @NotNull(message = "{validation.not-null}")
        @Valid
        @Schema(description = "Energy requested. Its unit must be the same unit of the station and its amount must be greater than zero.")
        EnergyResource requestedEnergy,

        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "^[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}$", message = "{validation.date-time}")
        @Schema(description = "Date and time of the request in America/Lima, with the format yyyy-MM-dd HH:mm:ss. It cannot be in the future.", example = "2026-07-01 10:30:00")
        String requestedAt
) {
    /**
     * Validates that the requested energy is greater than zero. A null energy or amount is reported by
     * their own constraints, so it is accepted here.
     *
     * @return {@code true} when the requested energy is greater than zero or is not informed
     */
    @AssertTrue(message = "{validation.requested-energy-positive}")
    @Schema(hidden = true)
    public boolean isRequestedEnergyPositive() {
        return requestedEnergy == null
                || requestedEnergy.amount() == null
                || requestedEnergy.amount().signum() > 0;
    }
}
