package com.electromove.charging.platform.u20211c201.charging.application.commandservices;

import com.electromove.charging.platform.u20211c201.charging.domain.model.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u20211c201.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u20211c201.shared.application.result.Result;

/**
 * Application service contract for commands over the ChargingSession aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface ChargingSessionCommandService {
    /**
     * Handles the registration of a charging session. The session is saved and the energy of the station
     * is reserved in one single transaction: either both changes are committed or none of them is.
     *
     * @param command command containing the session data
     * @return the identifier of the registered session or an application error
     * @see CreateChargingSessionCommand
     */
    Result<Long, ApplicationError> handle(CreateChargingSessionCommand command);
}
