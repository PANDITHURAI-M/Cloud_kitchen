package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tenant_setup")
public class TenantSetup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "setup_code")
    private String setupCode;

    @Column(name = "setup_description")
    private String setupDescription;

    @Column(name = "value")
    private String value;

    @Column(name = "is_active")
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenants tenant;
}
