package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="subscription_feature_mapping")
@Getter
@Setter
public class SubscriptionFeatureMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="mapping_id")
    private long id;

    @ManyToOne
    @JoinColumn(name="subscription_plan_id")
    private SubscriptionPlans subscriptionPlanId;

    @ManyToOne
    @JoinColumn(name="feature_flag_id")
    private FeatureFlags featureFlagId;

    @Column(name="feature_limit_value")
    private String featureLimitValue;

    @Column(name="period_type")
    private String periodType;

    @Column(name="is_enabled")
    private Boolean isEnabled;

    @Column(name="disabled_at",nullable = true)
    private LocalDateTime disabledAt;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_At")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name="created_by")
    private Users createdBy;

    @ManyToOne
    @JoinColumn(name="updated_by")
    private Users updatedBy;
}
