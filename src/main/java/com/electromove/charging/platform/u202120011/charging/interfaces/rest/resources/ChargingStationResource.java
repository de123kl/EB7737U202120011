package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.StationStatus;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ChargingStation", description = "A station with calculated availability and reservable energy.")
public record ChargingStationResource(
        Long id,
        String stationCode,
        String locationCode,
        EnergyResource availableEnergy,
        Long activeSessionId,
        StationStatus stationStatus) {
}
