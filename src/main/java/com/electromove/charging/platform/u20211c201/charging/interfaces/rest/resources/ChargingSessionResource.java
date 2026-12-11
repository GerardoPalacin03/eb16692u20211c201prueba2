package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Charging session response. The audit attributes are intentionally not exposed.
 *
 * @param id              the session identifier
 * @param stationId       the station identifier
 * @param vehiclePlate    the plate of the vehicle
 * @param requestedEnergy the energy requested
 * @param requestedAt     the date and time of the request with the format yyyy-MM-dd HH:mm:ss
 * @param sessionStatus   the status of the session
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "ChargingSessionResponse",
        description = "Charging session information response",
        example = "{\"id\": 1, \"stationId\": 1, \"vehiclePlate\": \"ABC123\", \"requestedEnergy\": {\"amount\": 25.00, \"unit\": \"KWH\"}, \"requestedAt\": \"2026-07-01 10:30:00\", \"sessionStatus\": \"PENDING\"}"
)
public record ChargingSessionResource(
        @Schema(description = "Charging session unique identifier", example = "1")
        Long id,

        @Schema(description = "Identifier of the charging station", example = "1")
        Long stationId,

        @Schema(description = "Vehicle plate", example = "ABC123")
        String vehiclePlate,

        @Schema(description = "Energy requested")
        EnergyResource requestedEnergy,

        @Schema(description = "Date and time of the request", example = "2026-07-01 10:30:00")
        String requestedAt,

        @Schema(description = "Status of the session. A registered session is PENDING.", example = "PENDING")
        String sessionStatus
) {
}
