package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.enums.CurrentStatus;
import com.coherent.kyntra_auth_service.enums.DeliveryType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "self_delivery_assignment")
@Getter
@Setter
public class SelfDeliveryAssignment extends BaseAuditableEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Orders orderId;

    @ManyToOne
    @JoinColumn(name = "exec_id")
    private DeliveryExecutives deliveryExecutiveId;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status")
    private CurrentStatus currentStatus;

    @Column(name = "assigned_at")
    private LocalDateTime assignedAt;

    @Column(name = "delivered_at")
    private LocalDateTime deliveredAt;

    @Column(name = "otp_code")
    private int otpCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_type")
    private DeliveryType deliveryType;

    @Column(name = "is_active")
    protected Boolean isActive;
}
