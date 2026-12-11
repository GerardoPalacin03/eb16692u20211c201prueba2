package com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

import java.math.BigDecimal;

/**
 * Immutable value object that represents an amount of energy.
 *
 * <p>It lives in the shared kernel because it is used by the aggregates of the charging bounded context.
 * The amount is never rounded: a value that does not fit the rules is rejected when the value object is created,
 * so an invalid energy can never exist inside the domain.</p>
 *
 * <p>Two instances are equivalent when they have the same numeric amount and the same unit, regardless of
 * the decimal scale, so {@code 10}, {@code 10.0} and {@code 10.00} are the same energy.</p>
 *
 * @param amount the amount of energy. Cannot be null or negative, has at most two decimals and fits DECIMAL(15,2).
 * @param unit   the unit of the amount. Cannot be null.
 * @author Palacin Lazo Gerardo Valentin
 */
@NullMarked
public record Energy(BigDecimal amount, EnergyUnit unit) {
    private static final int MAX_DECIMALS = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    /**
     * Compact constructor for {@link Energy}.
     *
     * @throws IllegalArgumentException if the amount or the unit is null, the amount is negative,
     *                                  has more than two decimals or does not fit DECIMAL(15,2).
     */
    public Energy {
        if (amount == null) {
            throw new IllegalArgumentException("Energy amount cannot be null");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Energy unit cannot be null");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Energy amount cannot be negative");
        }
        var normalized = amount.stripTrailingZeros();
        if (normalized.scale() > MAX_DECIMALS) {
            throw new IllegalArgumentException("Energy amount cannot have more than two decimals");
        }
        if (normalized.precision() - normalized.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Energy amount does not fit DECIMAL(15,2)");
        }
    }

    /**
     * Subtracts another energy from this one.
     *
     * @param other the energy to subtract. Must have the same unit as this energy.
     * @return a new {@link Energy} with the remaining amount. This instance is not modified.
     * @throws IllegalArgumentException if the units are different or the result would be negative.
     */
    public Energy subtract(Energy other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("Energy units must be the same to subtract");
        }
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Energy subtraction cannot produce a negative amount");
        }
        return new Energy(result, unit);
    }

    /**
     * Checks whether this energy uses the same unit as another one.
     *
     * @param other the energy to compare with.
     * @return {@code true} when both energies have exactly the same unit.
     */
    public boolean hasSameUnitAs(Energy other) {
        return unit == other.unit;
    }

    /**
     * Checks whether this energy is strictly greater than zero.
     *
     * @return {@code true} when the amount is greater than zero.
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * Checks whether this energy is strictly greater than another one with the same unit.
     *
     * @param other the energy to compare with. Must have the same unit as this energy.
     * @return {@code true} when this amount is greater than the other amount.
     * @throws IllegalArgumentException if the units are different.
     */
    public boolean isGreaterThan(Energy other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("Energy units must be the same to compare");
        }
        return amount.compareTo(other.amount) > 0;
    }

    /**
     * Two energies are equal when they have the same numeric amount (ignoring scale) and the same unit.
     *
     * @param object the object to compare with.
     * @return {@code true} when both energies are equivalent.
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        return object instanceof Energy other
                && unit == other.unit
                && amount.compareTo(other.amount) == 0;
    }

    /**
     * Hash code consistent with {@link #equals(Object)}: it ignores the scale of the amount.
     *
     * @return the hash code.
     */
    @Override
    public int hashCode() {
        return 31 * amount.stripTrailingZeros().hashCode() + unit.hashCode();
    }
}
