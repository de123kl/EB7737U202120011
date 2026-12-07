package com.electromove.charging.platform.u202120011.charging.domain.model.events;

import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

public record ChargingSessionCreatedEvent(
        Long stationId,
        Long sessionId,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {
}
