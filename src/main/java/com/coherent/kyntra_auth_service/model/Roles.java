package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="roles")
@Getter
@Setter
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="role_id")
    private long id;

    @Column(name="role_name")
    private String roleName;

    @Column(name="role_code")
    private String roleCode;

    @Column(name="description")
    private String description;

    @Column(name="role_type")
    private String roleType;

    @ManyToOne
    @JoinColumn(name="client_id")
    private Client clientId;

    @Column(name="tenant_id")
    private Long tenantId;

    @Column(name="role_scope")
    private String roleScope;

    @Column(name="is_active")
    private Boolean isActive;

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
    private Boolean isDeleted;

    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<RolePermissions> rolePermissions;
}
