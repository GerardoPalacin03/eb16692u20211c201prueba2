package com.electromove.charging.platform.u20211c201.charging.domain.model.queries;

/**
 * Query to get a charging session by its identifier.
 *
 * @param chargingSessionId the identifier of the charging session
 * @author Palacin Lazo Gerardo Valentin
 */
public record GetChargingSessionByIdQuery(Long chargingSessionId) {
}
