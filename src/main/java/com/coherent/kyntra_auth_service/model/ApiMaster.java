package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="api_master")
@Getter
@Setter
public class ApiMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="api_id")
    private long id;

    @ManyToOne
    @JoinColumn(name="permission_id")
    private Permissions permissionId;

    @Column(name="api_path")
    private String apiPath;

    @Column(name="method")
    private String method;

    @Column(name="description")
    private String description;
}
