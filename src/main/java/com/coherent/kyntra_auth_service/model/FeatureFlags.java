package com.coherent.kyntra_auth_service.model;

import com.coherent.kyntra_auth_service.enums.FeatureDataType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="feature_flags")
@Getter
@Setter
public class FeatureFlags {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="feature_flag_id")
    private long id;

    @Column(name="feature_key")
    private String featureKey;

    @Column(name="feature_name")
    private String featureName;

    @Column(name="description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name="feature_data_type")
    private FeatureDataType featureDataType;

    @Column(name="category")
    private String category;

    @Column(name="is_global_enabled")
    private Boolean isGlobalEnabled;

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

    @Column(name="is_active")
    private Boolean isActive;

}
