package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargingSessionJpaRepository extends JpaRepository<ChargingSessionPersistenceEntity, Long> {
}
