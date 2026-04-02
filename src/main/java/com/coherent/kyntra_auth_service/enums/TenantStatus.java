package com.coherent.kyntra_auth_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TenantStatus {
    ACTIVE("active"),
    INACTIVE("inactive"),
    SUSPENDED("suspended"),
    MAINTENANCE("maintenance");

    private final String statusValue;
    TenantStatus(String statusValue) {

        this.statusValue=statusValue;
    }

    @JsonCreator
    public static TenantStatus fromJson(String value) {
        if (value == null) return null;

        for (TenantStatus status : TenantStatus.values()) {
            if (status.statusValue.equalsIgnoreCase(value)) {
                return status;
            }
        }

        throw new IllegalArgumentException("Invalid TenantStatus: " + value);
    }
}
