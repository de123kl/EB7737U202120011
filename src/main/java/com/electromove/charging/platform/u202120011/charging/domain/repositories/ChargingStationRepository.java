package com.electromove.charging.platform.u202120011.charging.domain.repositories;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

public interface ChargingStationRepository {

    ChargingStation save(ChargingStation station);

    Optional<ChargingStation> findById(Long id);

    List<ChargingStation> findAll();

    boolean existsByStationCode(String stationCode);
}
