package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenants tenant;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "order_code")
    private String orderCode;

    @Column(name = "subtotal")
    private BigDecimal subtotal;

    @Column(name = "tax_total")
    private BigDecimal taxTotal;

    @Column(name = "discount_total")
    private BigDecimal discountTotal;

    @Column(name = "delivery_charge")
    private BigDecimal deliveryCharge;

    @Column(name = "grand_total")
    private BigDecimal grandTotal;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "order_status")
    private String orderStatus;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_active")
    private Boolean isActive;
}
