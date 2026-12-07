package com.electromove.charging.platform.u202120011.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202120011.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202120011.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {

    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");
    private static final String VEHICLE_PLATE_PATTERN = "^[A-Z]{3}[0-9]{3}$";

    private final Long id;
    private final Long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;

    private ChargingSession(
            Long id,
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("validation.session.id.positive");
        }
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("validation.session.station-id.positive");
        }
        if (vehiclePlate == null || !vehiclePlate.matches(VEHICLE_PLATE_PATTERN)) {
            throw new IllegalArgumentException("validation.vehicle-plate.format");
        }
        if (requestedEnergy == null) {
            throw new IllegalArgumentException("validation.requested-energy.required");
        }
        if (requestedEnergy.amount().signum() <= 0) {
            throw new IllegalArgumentException("validation.requested-energy.positive");
        }
        if (sessionStatus == null) {
            throw new IllegalArgumentException("validation.session-status.required");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("validation.requested-at.required");
        }
        this.id = id;
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.sessionStatus = sessionStatus;
        this.requestedAt = requestedAt;
    }

    public static ChargingSession create(
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            LocalDateTime requestedAt,
            Clock clock) {
        if (clock == null) {
            throw new IllegalArgumentException("validation.clock.required");
        }
        LocalDateTime limaNow = LocalDateTime.now(clock.withZone(LIMA_ZONE));
        if (requestedAt == null) {
            throw new IllegalArgumentException("validation.requested-at.required");
        }
        if (requestedAt.isAfter(limaNow)) {
            throw new IllegalArgumentException("validation.requested-at.not-future");
        }
        return new ChargingSession(
                null, stationId, vehiclePlate, requestedEnergy, SessionStatus.PENDING, requestedAt);
    }

    public static ChargingSession reconstitute(
            Long id,
            Long stationId,
            String vehiclePlate,
            Energy requestedEnergy,
            SessionStatus sessionStatus,
            LocalDateTime requestedAt) {
        return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
    }

    public void registerCreatedEvent() {
        if (id == null) {
            throw new IllegalStateException("validation.session.id.required");
        }
        registerDomainEvent(new ChargingSessionCreatedEvent(
                stationId, id, requestedEnergy, requestedAt));
    }
}
