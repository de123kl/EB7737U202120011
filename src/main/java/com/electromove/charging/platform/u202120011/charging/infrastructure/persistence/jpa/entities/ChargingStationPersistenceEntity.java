package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202120011.shared.infrastructure.persistence.jpa.configuration.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "charging_station",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_charging_stations_station_code",
                columnNames = "station_code"))
public class ChargingStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "amount",
                    column = @Column(name = "available_energy_amount", precision = 15, scale = 2, nullable = false)),
            @AttributeOverride(
                    name = "unit",
                    column = @Column(name = "available_energy_unit", nullable = false, length = 3))
    })
    private EnergyPersistenceEmbeddable availableEnergy;

    private Long activeSessionId;

    @Version
    private Long version;
}
