package com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects;

/**
 * Availability of a charging station. It is calculated by the aggregate and never persisted.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public enum StationStatus {
    /**
     * The station has available energy and its connector is free.
     */
    AVAILABLE,
    /**
     * The station has no available energy or its connector is already taken.
     */
    UNAVAILABLE
}
