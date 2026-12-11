package com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects;

/**
 * Status of a charging session.
 *
 * <p>Only {@link #PENDING} is assigned by this version. The transitions to the other values, the
 * restitution of energy and the release of the connector are out of scope.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public enum SessionStatus {
    /**
     * The session was registered and its energy is reserved.
     */
    PENDING,
    /**
     * The session finished successfully.
     */
    COMPLETED,
    /**
     * The session was cancelled.
     */
    CANCELLED,
    /**
     * The session request was rejected. Rejected requests are never persisted.
     */
    REJECTED
}
