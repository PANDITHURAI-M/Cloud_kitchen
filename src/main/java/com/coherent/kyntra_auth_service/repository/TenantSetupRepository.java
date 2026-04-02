package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.TenantSetup;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TenantSetupRepository extends JpaRepository<TenantSetup,Long> {

    @Query(value = "SELECT * FROM tenant_setup WHERE tenant_id = :id AND is_active = true", nativeQuery = true)
    List<TenantSetup> findTenantAndSetup(@Param("id") Long id);



}
