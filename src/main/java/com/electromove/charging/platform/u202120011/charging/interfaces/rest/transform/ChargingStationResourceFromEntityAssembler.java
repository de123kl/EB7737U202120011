package com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.EnergyResource;

public final class ChargingStationResourceFromEntityAssembler {

    private ChargingStationResourceFromEntityAssembler() {
    }

    public static ChargingStationResource toResourceFromEntity(ChargingStation station) {
        return new ChargingStationResource(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                EnergyResource.fromDomain(station.getAvailableEnergy()),
                station.getActiveSessionId(),
                station.getStationStatus());
    }
}
