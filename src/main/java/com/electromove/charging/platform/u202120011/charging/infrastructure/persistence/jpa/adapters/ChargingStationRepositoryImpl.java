package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.assemblers.ChargingStationPersistenceAssembler;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.repositories.ChargingStationJpaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ChargingStationRepositoryImpl implements ChargingStationRepository {

    private final ChargingStationJpaRepository jpaRepository;
    private final ChargingStationPersistenceAssembler assembler;

    @Override
    @Transactional
    public ChargingStation save(ChargingStation station) {
        ChargingStationPersistenceEntity entity;
        if (station.getId() == null) {
            entity = assembler.toPersistenceEntity(station);
        } else {
            entity = jpaRepository.findById(station.getId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Charging station not found: " + station.getId()));
            assembler.updatePersistenceEntityFromDomain(station, entity);
        }
        return assembler.toDomainEntity(jpaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChargingStation> findById(Long id) {
        return jpaRepository.findById(id).map(assembler::toDomainEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChargingStation> findAll() {
        return jpaRepository.findAll().stream()
                .map(assembler::toDomainEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByStationCode(String stationCode) {
        return jpaRepository.existsByStationCode(stationCode);
    }
}
