package com.electromove.charging.platform.u202120011.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202120011.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202120011.charging.application.commands.SeedChargingStationsCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargingStationApplicationReadyEventHandler {

    private final ChargingStationCommandService chargingStationCommandService;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
    }
}
