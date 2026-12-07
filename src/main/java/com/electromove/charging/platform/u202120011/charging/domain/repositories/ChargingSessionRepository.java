package com.electromove.charging.platform.u202120011.charging.domain.repositories;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingSession;

import java.util.Optional;

public interface ChargingSessionRepository {

    ChargingSession save(ChargingSession session);

    Optional<ChargingSession> findById(Long id);
}
