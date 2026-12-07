package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargingStationJpaRepository extends JpaRepository<ChargingStationPersistenceEntity, Long> {

    boolean existsByStationCode(String stationCode);
}
