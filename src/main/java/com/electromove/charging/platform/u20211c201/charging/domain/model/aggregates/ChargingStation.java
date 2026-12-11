package com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates;

import com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects.ReservationRejection;
import com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u20211c201.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * ChargingStation aggregate root.
 *
 * <p>A station has a single connector. Its available energy is energy available for new reservations,
 * not the energy physically stored. The {@link StationStatus} is never stored: it is calculated from the
 * available energy and the active session. All the changes of the available energy and of the active
 * session go through {@link #reserve(Long, Energy)}.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {
    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^EM-[0-9]{6}$");

    /**
     * The unique identifier of the station.
     */
    private Long id;

    /**
     * The unique code of the station, with the format EM-XXXXXX where X is a digit.
     */
    private String stationCode;

    /**
     * The code of the location of the station.
     */
    private String locationCode;

    /**
     * The energy available for new reservations.
     */
    private Energy availableEnergy;

    /**
     * The session that occupies the connector, or {@code null} when the connector is free.
     */
    private Long activeSessionId;

    /**
     * Optimistic locking token read together with the station. It is not a business attribute: it travels
     * with the aggregate so the repository adapter can save the station with the version that was originally read.
     */
    private Long version;

    /**
     * Protected default constructor used by {@link #reconstitute}.
     */
    protected ChargingStation() {
    }

    /**
     * Creates a new station with a free connector.
     *
     * @param stationCode     the station code, with the format EM-XXXXXX.
     * @param locationCode    the location code. Cannot be null or blank.
     * @param availableEnergy the initial available energy. Cannot be null.
     * @throws IllegalArgumentException if any value is missing or the station code has an invalid format.
     */
    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("Station code must have the format EM-XXXXXX with six digits");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code cannot be null or blank");
        }
        if (availableEnergy == null) {
            throw new IllegalArgumentException("Available energy cannot be null");
        }
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = null;
    }

    /**
     * Reconstitutes an existing station from persistence state.
     *
     * @param id              the unique identifier.
     * @param stationCode     the station code.
     * @param locationCode    the location code.
     * @param availableEnergy the available energy.
     * @param activeSessionId the active session id, or {@code null}.
     * @param version         the optimistic locking version read together with the station.
     * @return the reconstituted {@link ChargingStation} instance.
     */
    public static ChargingStation reconstitute(
            Long id,
            String stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId,
            Long version) {
        var station = new ChargingStation();
        station.id = id;
        station.stationCode = stationCode;
        station.locationCode = locationCode;
        station.availableEnergy = availableEnergy;
        station.activeSessionId = activeSessionId;
        station.version = version;
        return station;
    }

    /**
     * Calculates the status of the station. It is AVAILABLE only when there is energy to reserve
     * and the connector is free.
     *
     * @return {@link StationStatus#AVAILABLE} or {@link StationStatus#UNAVAILABLE}
     */
    public StationStatus getStationStatus() {
        return availableEnergy.isPositive() && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    /**
     * Checks whether the station can accept a new charging session.
     *
     * @return {@code true} only when the station status is {@link StationStatus#AVAILABLE}
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Checks whether a session already reserved this station. It is used to make the handling of
     * the creation event idempotent.
     *
     * @param sessionId the session identifier
     * @return {@code true} when the session is the active session of this station
     */
    public boolean hasProcessedSession(Long sessionId) {
        return sessionId.equals(activeSessionId);
    }

    /**
     * Validates, in order, whether this station can reserve the requested energy: station eligibility,
     * same unit and enough available energy.
     *
     * @param requestedEnergy the energy to reserve
     * @return the first {@link ReservationRejection} found, or empty when the reservation is possible
     */
    public Optional<ReservationRejection> validateReservationOf(Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            return Optional.of(ReservationRejection.STATION_UNAVAILABLE);
        }
        if (!availableEnergy.hasSameUnitAs(requestedEnergy)) {
            return Optional.of(ReservationRejection.UNIT_MISMATCH);
        }
        if (requestedEnergy.isGreaterThan(availableEnergy)) {
            return Optional.of(ReservationRejection.INSUFFICIENT_ENERGY);
        }
        return Optional.empty();
    }

    /**
     * Reserves energy for a session: discounts it from the available energy and occupies the connector.
     *
     * @param sessionId       the session that occupies the connector
     * @param requestedEnergy the energy to discount
     * @throws IllegalStateException if the reservation is not possible, see {@link #validateReservationOf(Energy)}
     */
    public void reserve(Long sessionId, Energy requestedEnergy) {
        validateReservationOf(requestedEnergy).ifPresent(rejection -> {
            throw new IllegalStateException("Reservation rejected: " + rejection);
        });
        this.availableEnergy = availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
}
