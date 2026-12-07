package com.electromove.charging.platform.u202120011.charging.application.internal.queryservices;

import com.electromove.charging.platform.u202120011.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202120011.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {

    private final ChargingStationRepository chargingStationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
