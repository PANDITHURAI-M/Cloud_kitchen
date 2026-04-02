package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="client_subscription_plan_mapping")
@Setter
@Getter
public class ClientSubscriptionPlanMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="client_subscription_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name="client_id")
    private Client clientId;

    @ManyToOne
    @JoinColumn(name="subscription_plan_id")
    private SubscriptionPlans subscriptionPlanId;

    @Column(name="status")
    private String status;

    @Column(name="subscription_start_date")
    private LocalDateTime subscriptionStartDate;

    @Column(name="subscription_end_date")
    private LocalDateTime subscriptionEndDate;
}
