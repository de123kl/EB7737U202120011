package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.StationStatus;

public record ChargingStationResource(
        Long id,
        String stationCode,
        String locationCode,
        EnergyResource availableEnergy,
        Long activeSessionId,
        StationStatus stationStatus) {
}
