package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="subscription_permission_mapping")
@Getter
@Setter
public class SubscriptionPermissionMapping extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="permission_mapping_id")
    private long id;

    @ManyToOne
    @JoinColumn(name="subscription_plan_id")
    private SubscriptionPlans subscriptionPlanId;

    @ManyToOne
    @JoinColumn(name="permission_id")
    private Permissions permissionId;

    @ManyToOne
    @JoinColumn(name="module_mapping_id")
    private SubscriptionModuleMapping moduleMappingId;

    @Column(name="is_enabled")
    private Boolean isEnabled;

    @Column(name="is_deleted")
    private Boolean isDeleted;
}
