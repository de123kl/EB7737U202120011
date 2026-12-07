package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import org.springframework.stereotype.Component;

@Component
public class ChargingStationPersistenceAssembler {

    public ChargingStationPersistenceEntity toPersistenceEntity(ChargingStation station) {
        ChargingStationPersistenceEntity entity = new ChargingStationPersistenceEntity();
        updatePersistenceEntityFromDomain(station, entity);
        return entity;
    }

    public void updatePersistenceEntityFromDomain(
            ChargingStation station,
            ChargingStationPersistenceEntity entity) {
        entity.setStationCode(station.getStationCode());
        entity.setLocationCode(station.getLocationCode());
        entity.setAvailableEnergy(new EnergyPersistenceEmbeddable(station.getAvailableEnergy()));
        entity.setActiveSessionId(station.getActiveSessionId());
    }

    public ChargingStation toDomainEntity(ChargingStationPersistenceEntity entity) {
        return ChargingStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                entity.getAvailableEnergy().toDomain(),
                entity.getActiveSessionId());
    }
}
