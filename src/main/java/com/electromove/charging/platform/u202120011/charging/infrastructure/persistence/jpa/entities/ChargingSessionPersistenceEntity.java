package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202120011.shared.infrastructure.persistence.jpa.configuration.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "charging_session")
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "amount",
                    column = @Column(name = "requested_energy_amount", precision = 15, scale = 2, nullable = false)),
            @AttributeOverride(
                    name = "unit",
                    column = @Column(name = "requested_energy_unit", nullable = false, length = 3))
    })
    private EnergyPersistenceEmbeddable requestedEnergy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SessionStatus sessionStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
