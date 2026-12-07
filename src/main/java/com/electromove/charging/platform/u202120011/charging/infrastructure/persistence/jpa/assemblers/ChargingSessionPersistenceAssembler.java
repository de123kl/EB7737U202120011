package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import org.springframework.stereotype.Component;

@Component
public class ChargingSessionPersistenceAssembler {

    public ChargingSessionPersistenceEntity toPersistenceEntity(ChargingSession session) {
        ChargingSessionPersistenceEntity entity = new ChargingSessionPersistenceEntity();
        updatePersistenceEntityFromDomain(session, entity);
        return entity;
    }

    public void updatePersistenceEntityFromDomain(
            ChargingSession session,
            ChargingSessionPersistenceEntity entity) {
        entity.setStationId(session.getStationId());
        entity.setVehiclePlate(session.getVehiclePlate());
        entity.setRequestedEnergy(new EnergyPersistenceEmbeddable(session.getRequestedEnergy()));
        entity.setSessionStatus(session.getSessionStatus());
        entity.setRequestedAt(session.getRequestedAt());
    }

    public ChargingSession toDomainEntity(ChargingSessionPersistenceEntity entity) {
        return ChargingSession.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                entity.getRequestedEnergy().toDomain(),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }
}
