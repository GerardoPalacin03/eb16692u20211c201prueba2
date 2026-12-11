package com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects;

/**
 * Reasons why a charging station refuses to reserve energy for a charging session.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public enum ReservationRejection {
    /**
     * The station is not eligible for charging: it has no available energy or its connector is taken.
     */
    STATION_UNAVAILABLE,
    /**
     * The unit of the requested energy is different from the unit of the station.
     */
    UNIT_MISMATCH,
    /**
     * The requested energy exceeds the available energy of the station.
     */
    INSUFFICIENT_ENERGY
}
