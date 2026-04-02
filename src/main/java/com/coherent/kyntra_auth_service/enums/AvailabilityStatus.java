package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum AvailabilityStatus {

    ONLINE,
    OFFLINE,
    BUSY,
    ON_BREAK;

    @JsonCreator
    public static AvailabilityStatus fromJson(String input) {
        if (input == null) return null;


        String normalized = input.trim()
                .replace(" ", "")
                .replace("-", "")
                .replace("_", "")
                .toUpperCase();

        for (AvailabilityStatus status : values()) {
            String enumNormalized = status.name().replace("_", "");
            if (enumNormalized.equalsIgnoreCase(normalized)) {
                return status;
            }
        }

        throw new IllegalArgumentException("Invalid AvailabilityStatus: " + input);
    }
}
