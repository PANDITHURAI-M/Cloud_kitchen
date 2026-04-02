package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.enums.RequestStatus;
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

import java.math.BigDecimal;

@Entity
@Table(name = "aggregator_delivery_assignment")
@Getter
@Setter
public class AggregatorDeliveryAssignment extends BaseAuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Orders orderId;

    @ManyToOne
    @JoinColumn(name = "aggregator_id")
    private AggregatorPartners aggregatorPartners;

    @Column(name = "aggregator_order_id")
    private String aggregatorOrderId;

    @Column(name = "commission_amount")
    private BigDecimal commissionAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "request_status")
    private RequestStatus requestStatus;

    @Column(name = "rider_name")
    private String riderName;

    @Column(name = "tracking_link")
    private String trackingLink;

    @Column(name = "is_active")
    protected Boolean isActive;

}
