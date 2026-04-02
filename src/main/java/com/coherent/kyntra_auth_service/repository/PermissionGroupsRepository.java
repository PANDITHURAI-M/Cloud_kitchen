package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.PermissionGroups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PermissionGroupsRepository extends JpaRepository<PermissionGroups,Long> {
    Optional<PermissionGroups> findByIdAndIsDeletedFalse(Long id);
}
