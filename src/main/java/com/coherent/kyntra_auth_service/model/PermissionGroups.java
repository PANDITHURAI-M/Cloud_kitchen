package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="permission_groups")
@Getter
@Setter
public class PermissionGroups {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="group_id")
    private long id;

    @Column(name="group_name")
    private String groupName;

    @Column(name="description")
    private String description;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name="module_id")
    private Modules moduleId;

    @ManyToOne
    @JoinColumn(name="created_by")
    private Users createdBy;

    @ManyToOne
    @JoinColumn(name="updated_by")
    private Users updatedBy;

    @Column(name="is_deleted")
    private boolean isDeleted;
}
