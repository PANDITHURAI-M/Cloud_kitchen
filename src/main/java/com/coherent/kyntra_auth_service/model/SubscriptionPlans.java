package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="subscription_plans")
@Getter
@Setter
public class SubscriptionPlans {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="plan_id")
    private long id;

    @Column(name="plan_name")
    private String planName;

    @Column(name="plan_code")
    private String planCode;

    @Column(name="description")
    private String description;

    @Column(name="price_per_month")
    private double pricePerMonth;

    @Column(name="price_per_year")
    private double pricePerYear;

    @Column(name="currency")
    private String currency;

    @Column(name="is_active")
    private Boolean isActive;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name="created_by")
    private Users createdBy;

    @ManyToOne
    @JoinColumn(name="updated_by")
    private Users updatedBy;

    @Column(name="is_deleted")
    private Boolean isDeleted;
}
