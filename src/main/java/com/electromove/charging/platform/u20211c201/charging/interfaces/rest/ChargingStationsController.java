package com.electromove.charging.platform.u20211c201.charging.interfaces.rest;

import com.electromove.charging.platform.u20211c201.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u20211c201.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u20211c201.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u20211c201.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST controller that exposes the charging station resources. Only the query of all stations is available.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Charging station query endpoints")
public class ChargingStationsController {
    private final ChargingStationQueryService chargingStationQueryService;

    /**
     * Constructor.
     *
     * @param chargingStationQueryService the {@link ChargingStationQueryService} instance
     */
    public ChargingStationsController(ChargingStationQueryService chargingStationQueryService) {
        this.chargingStationQueryService = chargingStationQueryService;
    }

    /**
     * Gets all the charging stations.
     *
     * @return the list of {@link ChargingStationResource}
     */
    @GetMapping
    @Operation(
            summary = "Get all charging stations",
            description = "Returns all the charging stations with their available energy, their active session (null when the connector is free) "
                    + "and their calculated status. The audit attributes and the persistence version are not returned.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Charging stations retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ChargingStationResource.class)))
            )
    })
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var stations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = stations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
