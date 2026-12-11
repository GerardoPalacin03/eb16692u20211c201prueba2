package com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Charging station response. The audit attributes and the persistence version are intentionally not exposed.
 *
 * @param id              the station identifier
 * @param stationCode     the unique code of the station
 * @param locationCode    the code of the location
 * @param availableEnergy the energy available for new reservations
 * @param activeSessionId the session that occupies the connector, or null when it is free
 * @param stationStatus   the calculated status of the station
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "ChargingStationResponse",
        description = "Charging station information response",
        example = "{\"id\": 1, \"stationCode\": \"EM-200001\", \"locationCode\": \"LIM01\", \"availableEnergy\": {\"amount\": 55.00, \"unit\": \"KWH\"}, \"activeSessionId\": 1, \"stationStatus\": \"UNAVAILABLE\"}"
)
public record ChargingStationResource(
        @Schema(description = "Charging station unique identifier", example = "1")
        Long id,

        @Schema(description = "Station code with the format EM-XXXXXX", example = "EM-200001")
        String stationCode,

        @Schema(description = "Location code", example = "LIM01")
        String locationCode,

        @Schema(description = "Energy available for new reservations")
        EnergyResource availableEnergy,

        @Schema(description = "Session that occupies the connector. It is null when the connector is free.", example = "1", nullable = true)
        Long activeSessionId,

        @Schema(description = "Calculated status: AVAILABLE when there is available energy and the connector is free, UNAVAILABLE otherwise.", example = "UNAVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
        String stationStatus
) {
}
