package com.coherent.kyntra_auth_service.model;


import com.coherent.kyntra_auth_service.enums.FoodType;
import com.coherent.kyntra_auth_service.enums.OutletType;
import com.coherent.kyntra_auth_service.util.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "tenants")
@Getter
@Setter
public class Tenants{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(name = "tenant_name", nullable = false)
    private String tenantName;

    @Column(name = "tenant_code", nullable = false)
    private String tenantCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "outlet_type")
    private OutletType outletType;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "alternate_phone_number")
    private String alternatePhoneNumber;

    @Column(name = "address_line", columnDefinition = "text", nullable = false)
    private String addressLine;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "country")
    private String country;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "latitude")
    private BigDecimal latitude;

    @Column(name = "longitude")
    private BigDecimal longitude;

    @Column(name = "fssai_no")
    private String fssaiNo;

    @Column(name = "gst_number")
    private String gstNumber;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "operating_hours", columnDefinition = "jsonb")
    private Map<String, String> operatingHours;

    @Enumerated(EnumType.STRING)
    @Column(name = "food_type")
    private FoodType foodType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @Column(name = "is_delivery_enabled")
    private Boolean isDeliveryEnabled;

    @Column(name = "is_takeaway_enabled")
    private Boolean isTakeawayEnabled;


    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private Users createdBy;

    @ManyToOne
    @JoinColumn(name = "updated_by")
    private Users updatedBy;

    @Column(name = "is_active")
    private Boolean isActive;

    @OneToMany(mappedBy = "tenant",cascade = CascadeType.ALL)
    private List<TenantSetup> tenantSetupList;


}