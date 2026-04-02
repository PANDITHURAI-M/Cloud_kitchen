package com.coherent.kyntra_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardCountDto {

    private long clientCount;
    private long totalTenantCount;
    private long staffCount;
    private long suspendedCount;

    private long activeClient;
    private long inactiveClient;
    private long suspendedClient;

    private long activeTenant;
    private long inActiveTenant;
    private long suspendedTenant;

    private long activeStaff;
    private long inActiveStaff;
    private long suspendedStaff;

}
