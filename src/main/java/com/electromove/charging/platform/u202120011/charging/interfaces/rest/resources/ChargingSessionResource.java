package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.SessionStatus;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ChargingSession", description = "A registered pending charging session.")
public record ChargingSessionResource(
        Long id,
        Long stationId,
        String vehiclePlate,
        EnergyResource requestedEnergy,
        String requestedAt,
        SessionStatus sessionStatus) {
}
