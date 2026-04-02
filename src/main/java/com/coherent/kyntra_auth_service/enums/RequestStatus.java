package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum RequestStatus {

    REQUESTED,
    ACCEPTED,
    PICKED,
    DELIVERED,
    FAILED;

    @JsonCreator
    public static RequestStatus fromJson(String input) {
        if (input == null) return null;


        String normalized = input.trim()
                .replace(" ", "")
                .replace("-", "")
                .replace("_", "")
                .toUpperCase();

        for (RequestStatus status : values()) {
            String enumNormalized = status.name().replace("_", "");
            if (enumNormalized.equalsIgnoreCase(normalized)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid AvailabilityStatus: " + input);
    }
}
