package com.electromove.charging.platform.u20211c201.charging.application.internal.queryservices;

import com.electromove.charging.platform.u20211c201.charging.application.queryservices.ChargingSessionQueryService;
import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u20211c201.charging.domain.model.queries.GetChargingSessionByIdQuery;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingSessionRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves charging session read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class ChargingSessionQueryServiceImpl implements ChargingSessionQueryService {
    private final ChargingSessionRepository chargingSessionRepository;

    /**
     * Constructor.
     *
     * @param chargingSessionRepository the {@link ChargingSessionRepository} instance
     */
    public ChargingSessionQueryServiceImpl(ChargingSessionRepository chargingSessionRepository) {
        this.chargingSessionRepository = chargingSessionRepository;
    }

    @Override
    public Optional<ChargingSession> handle(GetChargingSessionByIdQuery query) {
        return chargingSessionRepository.findById(query.chargingSessionId());
    }
}
