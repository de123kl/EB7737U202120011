package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.EnergyUnit;

import java.math.BigDecimal;

public record EnergyResource(BigDecimal amount, EnergyUnit unit) {

    public static EnergyResource fromDomain(Energy energy) {
        return new EnergyResource(energy.amount(), energy.unit());
    }
}
