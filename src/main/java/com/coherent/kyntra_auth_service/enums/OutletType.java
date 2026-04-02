package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum OutletType {
    CLOUD_KITCHEN("Cloud kitchen"),
    RESTAURANT("Restaurant"),
    CAFE("Cafe"),
    FOOD_COURT("Food court");

    private final String value;

    OutletType(String value) {
        this.value = value;
    }

    @JsonCreator
    public static OutletType fromJson(String input) {
        if (input == null) return null;
        for (OutletType t: OutletType.values()) {
            if (t.name().equalsIgnoreCase(input)) return t;
        }
        for (OutletType t: OutletType.values()) {
            if (t.value != null && t.value.equalsIgnoreCase(input)) return t;
        }
        throw new IllegalArgumentException("Invalid outletType: " + input);
    }

}
