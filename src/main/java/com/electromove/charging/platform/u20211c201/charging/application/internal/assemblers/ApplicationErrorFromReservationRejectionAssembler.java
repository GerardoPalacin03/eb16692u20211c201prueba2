package com.electromove.charging.platform.u20211c201.charging.application.internal.assemblers;

import com.electromove.charging.platform.u20211c201.charging.domain.model.valueobjects.ReservationRejection;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationError;

/**
 * Assembler that translates a {@link ReservationRejection} into the {@link ApplicationError} that reports it.
 *
 * <p>The details of each error are message keys between braces. They are resolved with the language of the
 * request when the HTTP response is built, so the application layer does not depend on the locale.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public final class ApplicationErrorFromReservationRejectionAssembler {

    private ApplicationErrorFromReservationRejectionAssembler() {
    }

    /**
     * Translates a rejection into an application error.
     *
     * @param rejection the {@link ReservationRejection} to translate
     * @return 409 conflict when the station is unavailable, 422 business rule violation otherwise
     */
    public static ApplicationError toApplicationErrorFromRejection(ReservationRejection rejection) {
        return switch (rejection) {
            case STATION_UNAVAILABLE ->
                    ApplicationError.conflict("charging-station", "{error.charging.station-unavailable}");
            case UNIT_MISMATCH ->
                    ApplicationError.businessRuleViolation("energy-unit", "{error.charging.unit-mismatch}");
            case INSUFFICIENT_ENERGY ->
                    ApplicationError.businessRuleViolation("available-energy", "{error.charging.insufficient-energy}");
        };
    }
}
