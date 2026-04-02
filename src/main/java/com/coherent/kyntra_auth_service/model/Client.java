package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.enums.ClientType;
import com.coherent.kyntra_auth_service.util.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name="clients")
@Getter
@Setter
public class Client extends BaseAuditableEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="client_id")
    private long id;

    @Column(name="client_name")
    private String clientName;

    @Column(name="client_type_id")
    private ClientType clientTypeId;

    @Column(name="business_name")
    private String businessName;

    @Column(name="business_registration_number")
    private String businessRegistrationNumber;

    @Column(name="email")
    private String email;

    @Column(name="phone_number")
    private String phoneNumber;

    @Column(name="alternate_phone_number")
    private String alternatePhoneNumber;

    @Column(name="address")
    private String address;

    @Column(name="city")
    private String city;

    @Column(name="state")
    private String state;

    @Column(name="country")
    private String country;

    @Column(name="postal_code")
    private String postalCode;

    @Column(name="tax_id")
    private String taxId;

    @Column(name="logo_url")
    private String logoUrl;

    @Column(name="status")
    private Status status;

    @Column(name="onboarding_completed")
    private Boolean onBoardingCompleted;

    @Column(name="is_deleted")
    private Boolean isDeleted;

    @OneToMany
    private List<UserRole> userRoles;

    @OneToMany
    private List<Tenants> tenantsList;

}