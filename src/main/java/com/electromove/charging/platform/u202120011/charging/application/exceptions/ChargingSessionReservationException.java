package com.electromove.charging.platform.u202120011.charging.application.exceptions;

import com.electromove.charging.platform.u202120011.shared.application.result.ApplicationError;

public class ChargingSessionReservationException extends RuntimeException {

    private final ApplicationError applicationError;

    public ChargingSessionReservationException(ApplicationError applicationError) {
        super(applicationError.message());
        this.applicationError = applicationError;
    }

    public ApplicationError getApplicationError() {
        return applicationError;
    }
}
