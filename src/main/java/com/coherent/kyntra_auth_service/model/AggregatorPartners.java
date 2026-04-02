package com.coherent.kyntra_auth_service.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "aggregator_partners")
@Getter
@Setter
public class AggregatorPartners extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "api_key")
    private String apiKey;

    @Column(name = "api_endpoint")
    private String apiEndPoint;

    @Column(name = "api_auth_type")
    private String apiAuthType;

    @Column(name = "commission_percentage")
    private BigDecimal commissionPercentage;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenants tenant;

    @Column(name = "is_active")
    private Boolean isActive;
}
