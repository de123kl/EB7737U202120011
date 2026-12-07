package com.electromove.charging.platform.u202120011.charging.application.commandservices;

import com.electromove.charging.platform.u202120011.charging.application.commands.SeedChargingStationsCommand;

public interface ChargingStationCommandService {

    void handle(SeedChargingStationsCommand command);
}
