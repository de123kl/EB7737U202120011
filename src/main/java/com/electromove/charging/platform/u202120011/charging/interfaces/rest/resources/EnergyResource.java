package com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.EnergyUnit;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(name = "Energy", description = "An energy amount and its unit.")
public record EnergyResource(
        @NotNull(message = "{validation.energy.amount.required}")
        @DecimalMin(value = "0.01", message = "{validation.requested-energy.positive}")
        @Digits(integer = 13, fraction = 2, message = "{validation.energy.amount.scale}")
        BigDecimal amount,
        @NotNull(message = "{validation.energy.unit.required}")
        EnergyUnit unit) {

    public static EnergyResource fromDomain(Energy energy) {
        return new EnergyResource(energy.amount(), energy.unit());
    }
}
