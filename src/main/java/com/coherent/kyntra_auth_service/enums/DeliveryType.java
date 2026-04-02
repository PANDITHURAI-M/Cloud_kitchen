package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum DeliveryType {

    SELF
    ,AGGREGATOR;

    @JsonCreator
    public static DeliveryType fromJson(String input) {
        if (input == null) return null;


        String normalized = input.trim()
                .replace(" ", "")
                .replace("-", "")
                .replace("_", "")
                .toUpperCase();

        for (DeliveryType type : values()) {
            String enumNormalized = type.name().replace("_", "");
            if (enumNormalized.equalsIgnoreCase(normalized)) {
                return type;
            }
        }

        throw new IllegalArgumentException("Invalid AvailabilityStatus: " + input);
    }
}
