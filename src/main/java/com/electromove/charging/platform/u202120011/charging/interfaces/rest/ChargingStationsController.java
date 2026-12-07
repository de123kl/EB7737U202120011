package com.electromove.charging.platform.u202120011.charging.interfaces.rest;

import com.electromove.charging.platform.u202120011.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202120011.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/charging-stations")
@RequiredArgsConstructor
public class ChargingStationsController {

    private final ChargingStationQueryService chargingStationQueryService;

    @GetMapping
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var stations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = stations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
