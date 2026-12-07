package com.electromove.charging.platform.u202120011.charging.infrastructure.persistence.jpa.embeddables;

import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class EnergyPersistenceEmbeddable {

    @Column(precision = 15, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private EnergyUnit unit;

    public EnergyPersistenceEmbeddable(Energy energy) {
        this.amount = energy.amount();
        this.unit = energy.unit();
    }

    public Energy toDomain() {
        return new Energy(amount, unit);
    }
}
