package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.SessionStatus;

public record ChargingSessionResource(
        Long id,
        Long stationId,
        String vehiclePlate,
        EnergyResource requestedEnergy,
        String requestedAt,
        SessionStatus sessionStatus) {
}
