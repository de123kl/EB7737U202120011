package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.assemblers.ChargingSessionPersistenceAssembler;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.repositories.ChargingSessionJpaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ChargingSessionRepositoryImpl implements ChargingSessionRepository {

    private final ChargingSessionJpaRepository jpaRepository;
    private final ChargingSessionPersistenceAssembler assembler;

    @Override
    @Transactional
    public ChargingSession save(ChargingSession session) {
        if (session.getId() == null) {
            return assembler.toDomainEntity(jpaRepository.save(assembler.toPersistenceEntity(session)));
        }

        var entity = jpaRepository.findById(session.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Charging session not found: " + session.getId()));
        assembler.updatePersistenceEntityFromDomain(session, entity);
        return assembler.toDomainEntity(jpaRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChargingSession> findById(Long id) {
        return jpaRepository.findById(id).map(assembler::toDomainEntity);
    }
}
