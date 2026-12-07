package com.electromove.charging.platform.u202120011.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202120011.charging.application.exceptions.ChargingSessionReservationException;
import com.electromove.charging.platform.u202120011.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202120011.shared.application.result.ApplicationError;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class ChargingSessionCreatedEventHandler {

    private final ChargingStationRepository chargingStationRepository;

    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(ChargingSessionCreatedEvent event) {
        var station = chargingStationRepository.findById(event.stationId())
                .orElseThrow(() -> new ChargingSessionReservationException(new ApplicationError(
                        "CHARGING_STATION_NOT_FOUND",
                        "error.charging-station-not-found.message")));

        if (Objects.equals(station.getActiveSessionId(), event.sessionId())) {
            return;
        }
        if (!station.isEligibleForCharging()) {
            throw new ChargingSessionReservationException(new ApplicationError(
                    "CHARGING_STATION_CONFLICT",
                    "error.charging-station-conflict.message"));
        }
        if (station.getAvailableEnergy().unit() != event.requestedEnergy().unit()) {
            throw new ChargingSessionReservationException(new ApplicationError(
                    "ENERGY_UNIT_MISMATCH",
                    "error.energy-unit-mismatch.message"));
        }
        if (event.requestedEnergy().amount().compareTo(station.getAvailableEnergy().amount()) > 0) {
            throw new ChargingSessionReservationException(new ApplicationError(
                    "INSUFFICIENT_AVAILABLE_ENERGY",
                    "error.insufficient-available-energy.message"));
        }

        station.reserveEnergy(event.sessionId(), event.requestedEnergy());
        chargingStationRepository.save(station);
    }
}
