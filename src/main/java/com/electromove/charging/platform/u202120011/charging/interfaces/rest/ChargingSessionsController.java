package com.electromove.charging.platform.u202120011.charging.interfaces.rest;

import com.electromove.charging.platform.u202120011.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202120011.shared.interfaces.rest.transform.ResponseEntityAssembler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/charging-sessions")
@RequiredArgsConstructor
public class ChargingSessionsController {

    private final ChargingSessionCommandService chargingSessionCommandService;

    @PostMapping
    public ResponseEntity<?> createChargingSession(
            @Valid @RequestBody CreateChargingSessionResource resource) {
        var command = CreateChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = chargingSessionCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ChargingSessionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
