package com.coherent.kyntra_auth_service.model;


import com.coherent.kyntra_auth_service.enums.AvailabilityStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="delivery_executives")
@Getter
@Setter
public class DeliveryExecutives extends BaseAuditableEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users userId;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    @Column(name = "license_number")
    private String licenseNumber;

    @Column(name = "aadhar_no")
    private String aadharNo;

    @Column(name = "is_verified")
    private Boolean isVerified;

    @Enumerated(EnumType.STRING)
    @Column(name = "availability_status")
    private AvailabilityStatus availabilityStatus;

    @Column(name = "current_latitude")
    private double currentLatitude;

    @Column(name = "current_longitude")
    private double currentLongitude;

    @Column(name = "last_location_update")
    private LocalDateTime lastLocationUpdate;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client clientId;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenants tenantId;

    @Column(name = "is_active")
    protected Boolean isActive;
}
