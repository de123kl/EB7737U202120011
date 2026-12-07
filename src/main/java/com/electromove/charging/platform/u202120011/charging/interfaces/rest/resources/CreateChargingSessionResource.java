package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CreateChargingSessionRequest", description = "Data required to register a pending charging session.")
public record CreateChargingSessionResource(
        @NotNull(message = "{validation.session.station-id.required}")
        @Positive(message = "{validation.session.station-id.positive}")
        Long stationId,
        @NotBlank(message = "{validation.vehicle-plate.required}")
        String vehiclePlate,
        @NotNull(message = "{validation.requested-energy.required}")
        @Valid EnergyResource requestedEnergy,
        @NotBlank(message = "{validation.requested-at.required}")
        @Pattern(
                regexp = "^[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}$",
                message = "{validation.requested-at.format}")
        String requestedAt) {
}
