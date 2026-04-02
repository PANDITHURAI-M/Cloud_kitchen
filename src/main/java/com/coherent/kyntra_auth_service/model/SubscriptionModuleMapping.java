package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="subscription_module_mapping")
@Getter
@Setter
public class SubscriptionModuleMapping extends  BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="module_mapping_id")
    private long id;

    @ManyToOne
    @JoinColumn(name="subscription_plan_id")
    private SubscriptionPlans subscriptionPlanId;

    @ManyToOne
    @JoinColumn(name="module_id")
    private Modules moduleId;

    @Column(name="is_deleted")
    private Boolean isDeleted;

}
