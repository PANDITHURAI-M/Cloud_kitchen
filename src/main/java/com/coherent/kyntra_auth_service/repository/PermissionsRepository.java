package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.Permissions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionsRepository extends JpaRepository<Permissions,Long> {
    Optional<Permissions> findByIdAndIsDeletedFalse(long id);
}
