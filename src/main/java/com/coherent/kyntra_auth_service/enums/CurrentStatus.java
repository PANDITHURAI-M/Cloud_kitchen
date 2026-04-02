package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum CurrentStatus {

    ASSIGNED,
    PICKED_UP,
    ON_ROUTE,
    DELIVERED,
    FAILED;

    @JsonCreator
    public static CurrentStatus fromJson(String input) {
        if (input == null) return null;


        String normalized = input.trim()
                .replace(" ", "")
                .replace("-", "")
                .replace("_", "")
                .toUpperCase();

        for (CurrentStatus status : values()) {
            String enumNormalized = status.name().replace("_", "");
            if (enumNormalized.equalsIgnoreCase(normalized)) {
                return status;
            }
        }

        throw new IllegalArgumentException("Invalid AvailabilityStatus: " + input);
    }
}
