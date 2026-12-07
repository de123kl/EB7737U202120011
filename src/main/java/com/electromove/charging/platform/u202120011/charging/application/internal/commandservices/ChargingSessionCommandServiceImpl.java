package com.electromove.charging.platform.u202120011.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202120011.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202120011.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202120011.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202120011.shared.application.result.Result;
import com.electromove.charging.platform.u202120011.shared.infrastructure.events.DomainEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;

@Service
@RequiredArgsConstructor
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {

    private final ChargingSessionRepository chargingSessionRepository;
    private final ChargingStationRepository chargingStationRepository;
    private final DomainEventPublisher domainEventPublisher;

    @Override
    @Transactional
    public Result<ChargingSession, ApplicationError> handle(CreateChargingSessionCommand command) {
        var session = ChargingSession.create(
                command.stationId(),
                command.vehiclePlate(),
                command.requestedEnergy(),
                command.requestedAt(),
                Clock.systemUTC());

        var station = chargingStationRepository.findById(command.stationId());
        if (station.isEmpty()) {
            return Result.failure(new ApplicationError(
                    "CHARGING_STATION_NOT_FOUND",
                    "error.charging-station-not-found.message"));
        }

        var chargingStation = station.get();
        if (!chargingStation.isEligibleForCharging()) {
            return Result.failure(new ApplicationError(
                    "CHARGING_STATION_CONFLICT",
                    "error.charging-station-conflict.message"));
        }
        if (chargingStation.getAvailableEnergy().unit() != command.requestedEnergy().unit()) {
            return Result.failure(new ApplicationError(
                    "ENERGY_UNIT_MISMATCH",
                    "error.energy-unit-mismatch.message"));
        }
        if (command.requestedEnergy().amount().compareTo(
                chargingStation.getAvailableEnergy().amount()) > 0) {
            return Result.failure(new ApplicationError(
                    "INSUFFICIENT_AVAILABLE_ENERGY",
                    "error.insufficient-available-energy.message"));
        }

        var savedSession = chargingSessionRepository.save(session);
        savedSession.registerCreatedEvent();
        domainEventPublisher.publishAndClearEvents(savedSession);
        return Result.success(savedSession);
    }
}
