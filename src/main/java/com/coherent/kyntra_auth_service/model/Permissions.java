package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="permissions")
@Getter
@Setter
public class Permissions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="permission_id")
    private long id;

    @Column(name="permission_name")
    private String permissionName;

    @Column(name="permission_code")
    private String permissionCode;

    @ManyToOne
    @JoinColumn(name="module_id")
    private Modules modulesId;

    @ManyToOne
    @JoinColumn(name="group_id")
    private PermissionGroups groupsId;

    @Column(name="description")
    private String description;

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
