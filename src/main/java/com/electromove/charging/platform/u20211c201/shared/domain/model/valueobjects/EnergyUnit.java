package com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects;

/**
 * Units in which {@link Energy} can be expressed.
 *
 * <p>The names are software identifiers for kilowatt-hour ({@link #KWH}) and watt-hour ({@link #WH}).
 * No conversion between units is performed anywhere in the platform.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public enum EnergyUnit {
    /**
     * Kilowatt-hour.
     */
    KWH,
    /**
     * Watt-hour.
     */
    WH
}
