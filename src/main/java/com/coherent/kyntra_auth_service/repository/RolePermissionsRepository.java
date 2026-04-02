package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.RolePermissions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import java.util.Optional;

@Repository
public interface RolePermissionsRepository extends JpaRepository<RolePermissions,Long> {

    @Query(value = "select * from role_permissions where role_id = :id", nativeQuery = true)
    List<RolePermissions> findByRoleId(long id);

    Optional<RolePermissions> findByIdAndIsDeletedFalse(long id);

    @Query(
            value = " select * from role_permissions where role_id =:roleId  and permission_id=:permissionId ",
            nativeQuery = true
    )
    Optional<RolePermissions> findByRoleIdAndPermissionId(long roleId , long permissionId);
}
