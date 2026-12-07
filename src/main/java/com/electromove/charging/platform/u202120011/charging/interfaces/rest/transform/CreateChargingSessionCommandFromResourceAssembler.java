package com.electromove.charging.platform.u202120011.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202120011.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202120011.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.EnergyUnit;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;

public final class CreateChargingSessionCommandFromResourceAssembler {

    private static final DateTimeFormatter REQUESTED_AT_FORMATTER = new DateTimeFormatterBuilder()
            .appendPattern("uuuu-MM-dd HH:mm:ss")
            .toFormatter(Locale.ROOT)
            .withResolverStyle(ResolverStyle.STRICT);

    private CreateChargingSessionCommandFromResourceAssembler() {
    }

    public static CreateChargingSessionCommand toCommandFromResource(
            CreateChargingSessionResource resource) {
        Energy requestedEnergy = toEnergy(resource.requestedEnergy().amount(), resource.requestedEnergy().unit());
        LocalDateTime requestedAt;
        try {
            requestedAt = LocalDateTime.parse(resource.requestedAt(), REQUESTED_AT_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("validation.requested-at.format", exception);
        }
        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                requestedEnergy,
                requestedAt);
    }

    private static Energy toEnergy(java.math.BigDecimal amount, EnergyUnit unit) {
        return new Energy(amount, unit);
    }
}
