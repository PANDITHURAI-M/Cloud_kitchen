package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="modules")
@Getter
@Setter
public class Modules {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="module_id")
    private long id;

    @Column(name="module_name")
    private String moduleName;

    @Column(name="module_code")
    private String moduleCode;

    @Column(name="description")
    private String description;

    @Column(name="is_active")
    private boolean isActive;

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

    @Column(name="is_deleted")
    private boolean isDeleted;

}