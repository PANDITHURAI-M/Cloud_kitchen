package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.util.PeriodType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="client_feature_usage")
@Getter
@Setter
public class ClientFeatureUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="usage_id")
    private long usageId;

    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name="feature_flag_id")
    private FeatureFlags featureFlag;

    @Column(name="usage_count")
    private int usageCount;

    @Column(name="last_reset_at")
    private LocalDateTime lastResetAt;

    @Enumerated(EnumType.STRING )
    @Column(name="period_type")
    private PeriodType periodType;

    @Column(name="next_reset_at")
    private LocalDateTime nextResetAt;
}
