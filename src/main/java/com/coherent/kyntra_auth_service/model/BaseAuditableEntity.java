package com.coherent.kyntra_auth_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseAuditableEntity {


    @Column(name = "created_at")
    protected LocalDateTime createdAt;

    @Column(name = "updated_at")
    protected LocalDateTime updatedAt;

    @JoinColumn(name = "created_by")
    protected Long createdBy;

    @JoinColumn(name = "updated_by")
    protected Long updatedBy;


}
