package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum FoodType {
    VEG("veg"),
    NONVEG("nonVeg"),
    VEG_NONVEG("vegNonVeg");

    private final String foodTypeValue;

    FoodType( String foodTypeValue) {

        this.foodTypeValue = foodTypeValue;
    }

    @JsonCreator
    public static FoodType fromJson(String value) {
        if (value == null) return null;

        for (FoodType type : values()) {
            if (type.name().equalsIgnoreCase(value)||
                    (type.foodTypeValue != null && type.foodTypeValue.equalsIgnoreCase(value))) {
                return type;
            }
        }

        throw new IllegalArgumentException("Invalid FoodType: " + value);
    }

}
