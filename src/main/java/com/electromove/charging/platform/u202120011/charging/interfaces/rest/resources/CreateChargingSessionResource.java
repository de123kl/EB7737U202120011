package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateChargingSessionResource(
        @NotNull(message = "{validation.session.station-id.required}")
        @Positive(message = "{validation.session.station-id.positive}")
        Long stationId,
        @NotBlank(message = "{validation.vehicle-plate.required}")
        String vehiclePlate,
        @NotNull(message = "{validation.requested-energy.required}")
        @Valid EnergyResource requestedEnergy,
        @NotBlank(message = "{validation.requested-at.required}")
        String requestedAt) {
}
