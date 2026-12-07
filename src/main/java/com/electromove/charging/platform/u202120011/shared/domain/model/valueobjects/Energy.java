package com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Energy(BigDecimal amount, EnergyUnit unit) {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public Energy {
        if (amount == null) {
            throw new IllegalArgumentException("validation.energy.amount.required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("validation.energy.unit.required");
        }
        try {
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("validation.energy.amount.scale", exception);
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("validation.energy.amount.non-negative");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("validation.energy.amount.maximum");
        }
    }

    public Energy subtract(Energy other) {
        if (other == null) {
            throw new IllegalArgumentException("validation.energy.to-subtract.required");
        }
        if (unit != other.unit) {
            throw new IllegalArgumentException("validation.energy.units.must-match");
        }
        BigDecimal difference = amount.subtract(other.amount);
        if (difference.signum() < 0) {
            throw new IllegalArgumentException("validation.energy.result.non-negative");
        }
        return new Energy(difference, unit);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Energy energy)) {
            return false;
        }
        return amount.compareTo(energy.amount) == 0 && unit == energy.unit;
    }

    @Override
    public int hashCode() {
        return 31 * amount.stripTrailingZeros().hashCode() + unit.hashCode();
    }
}
