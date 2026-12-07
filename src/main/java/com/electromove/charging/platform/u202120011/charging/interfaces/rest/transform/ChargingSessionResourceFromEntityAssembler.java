package com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.EnergyResource;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class ChargingSessionResourceFromEntityAssembler {

    private static final DateTimeFormatter REQUESTED_AT_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss", Locale.ROOT);

    private ChargingSessionResourceFromEntityAssembler() {
    }

    public static ChargingSessionResource toResourceFromEntity(ChargingSession session) {
        return new ChargingSessionResource(
                session.getId(),
                session.getStationId(),
                session.getVehiclePlate(),
                EnergyResource.fromDomain(session.getRequestedEnergy()),
                session.getRequestedAt().format(REQUESTED_AT_FORMATTER),
                session.getSessionStatus());
    }
}
