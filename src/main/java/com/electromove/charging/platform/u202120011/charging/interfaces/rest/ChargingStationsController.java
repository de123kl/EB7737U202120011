package com.electromove.charging.platform.u202120011.charging.interfaces.rest;

import com.electromove.charging.platform.u202120011.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202120011.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/charging-stations")
@RequiredArgsConstructor
@Tag(name = "Charging Stations")
public class ChargingStationsController {

    private final ChargingStationQueryService chargingStationQueryService;

    @Operation(
            summary = "List charging stations",
            description = "Returns persisted stations with current reserved energy and calculated availability.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Charging stations returned.",
                    content = @Content(array = @ArraySchema(
                            schema = @Schema(implementation = ChargingStationResource.class))))
    })
    @GetMapping
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var stations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = stations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
