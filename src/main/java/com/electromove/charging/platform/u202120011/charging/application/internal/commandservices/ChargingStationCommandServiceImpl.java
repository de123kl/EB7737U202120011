package com.electromove.charging.platform.u202120011.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202120011.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202120011.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202120011.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202120011.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.EnergyUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChargingStationCommandServiceImpl implements ChargingStationCommandService {

    private final ChargingStationRepository chargingStationRepository;

    @Override
    @Transactional
    public void handle(SeedChargingStationsCommand command) {
        if (!chargingStationRepository.findAll().isEmpty()) {
            return;
        }

        initialStations().forEach(chargingStationRepository::save);
    }

    private List<ChargingStation> initialStations() {
        return List.of(
                ChargingStation.create("EM-200001", "LIM01", energy("80", EnergyUnit.KWH)),
                ChargingStation.create("EM-200002", "LIM02", energy("120000", EnergyUnit.WH)),
                ChargingStation.create("EM-200003", "LIM03", energy("0", EnergyUnit.KWH)),
                ChargingStation.create("EM-200004", "LIM04", energy("65.5", EnergyUnit.KWH))
        );
    }

    private Energy energy(String amount, EnergyUnit unit) {
        return new Energy(new BigDecimal(amount), unit);
    }
}
