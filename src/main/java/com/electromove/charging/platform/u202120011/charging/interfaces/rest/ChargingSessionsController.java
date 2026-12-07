package com.electromove.charging.platform.u202120011.charging.interfaces.rest;

import com.electromove.charging.platform.u202120011.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202120011.shared.interfaces.rest.transform.ResponseEntityAssembler;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Charging Sessions")
public class ChargingSessionsController {

    private final ChargingSessionCommandService chargingSessionCommandService;

    /**
     * Registers a charging session and reserves station energy.
     *
     * @param resource the session registration request
     * @return the created session with HTTP 201, or a localized error response
     */
    @Operation(
            summary = "Register a charging session",
            description = "Creates a pending session and reserves the requested energy at an eligible station.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Charging session created.",
                    content = @Content(schema = @Schema(implementation = ChargingSessionResource.class))),
            @ApiResponse(
                    responseCode = "400",
                    description = "Request data is invalid.",
                    content = @Content(schema = @Schema(implementation = org.springframework.http.ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "404",
                    description = "Charging station does not exist.",
                    content = @Content(schema = @Schema(implementation = org.springframework.http.ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "409",
                    description = "Charging station is unavailable or a concurrent update conflicted.",
                    content = @Content(schema = @Schema(implementation = org.springframework.http.ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "422",
                    description = "Energy unit differs or available energy is insufficient.",
                    content = @Content(schema = @Schema(implementation = org.springframework.http.ProblemDetail.class)))
    })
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
