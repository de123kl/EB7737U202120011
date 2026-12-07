package com.electromove.charging.platform.u202120011.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202120011.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202120011.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202120011.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {

    private static final String STATION_CODE_PATTERN = "^EM-[0-9]{6}$";

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;

    private ChargingStation(
            Long id,
            String stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("validation.station.id.positive");
        }
        if (stationCode == null || !stationCode.matches(STATION_CODE_PATTERN)) {
            throw new IllegalArgumentException("validation.station.code.format");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("validation.station.location.required");
        }
        if (activeSessionId != null && activeSessionId <= 0) {
            throw new IllegalArgumentException("validation.active-session.id.positive");
        }
        if (availableEnergy == null) {
            throw new IllegalArgumentException("validation.energy.required");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = activeSessionId;
    }

    public static ChargingStation create(String stationCode, String locationCode, Energy availableEnergy) {
        return new ChargingStation(null, stationCode, locationCode, availableEnergy, null);
    }

    public static ChargingStation reconstitute(
            Long id,
            String stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId) {
        return new ChargingStation(id, stationCode, locationCode, availableEnergy, activeSessionId);
    }

    public StationStatus getStationStatus() {
        return availableEnergy.amount().signum() > 0 && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public void reserveEnergy(Long sessionId, Energy requestedEnergy) {
        if (sessionId == null || sessionId <= 0) {
            throw new IllegalArgumentException("validation.session.id.positive");
        }
        if (requestedEnergy == null) {
            throw new IllegalArgumentException("validation.requested-energy.required");
        }
        if (requestedEnergy.amount().signum() <= 0) {
            throw new IllegalArgumentException("validation.requested-energy.positive");
        }
        if (!isEligibleForCharging()) {
            throw new IllegalStateException("error.charging-station.unavailable");
        }
        if (availableEnergy.unit() != requestedEnergy.unit()) {
            throw new IllegalArgumentException("validation.energy.units.must-match");
        }

        Energy remainingEnergy = availableEnergy.subtract(requestedEnergy);
        availableEnergy = remainingEnergy;
        activeSessionId = sessionId;
    }
}
