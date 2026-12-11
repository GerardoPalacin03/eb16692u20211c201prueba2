package com.electromove.charging.platform.u20211c201.charging.application.internal.queryservices;

import com.electromove.charging.platform.u20211c201.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u20211c201.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u20211c201.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u20211c201.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Application service that resolves charging station read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
    private final ChargingStationRepository chargingStationRepository;

    /**
     * Constructor.
     *
     * @param chargingStationRepository the {@link ChargingStationRepository} instance
     */
    public ChargingStationQueryServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
