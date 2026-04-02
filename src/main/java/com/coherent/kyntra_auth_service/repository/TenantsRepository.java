package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.Tenants;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface TenantsRepository extends JpaRepository<Tenants,Long> {

    boolean existsByEmail(String email);

    @Query(value = "SELECT * FROM tenants WHERE id = :id AND is_active = true", nativeQuery = true)
    Optional<Tenants> findByIdAndIsActiveTrue(@Param("id") Long id);

    Page<Tenants> findAllByAndIsActiveTrue(Pageable pageable);


    @Query(value = "select * from kyntra_auth.tenants t " +
            "where t.is_active = true AND (lower(t.tenant_name) like concat('%', lower(:search) ,'%')) ",nativeQuery = true)
    Page<Tenants> searchTenants(String search, Pageable pageable);



    @Query(
            value = """
        SELECT *
        FROM kyntra_auth.tenants t
        WHERE (:tenantStatus IS NULL OR t.status = :tenantStatus)
          AND (:search IS NULL OR LOWER(t.tenant_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM kyntra_auth.tenants t
        WHERE (:tenantStatus IS NULL OR t.status = :tenantStatus)
          AND (:search IS NULL OR LOWER(t.tenant_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            nativeQuery = true
    )
    Page<Tenants> searchUserAndTenants(
            @Param("tenantStatus") String tenantStatus,
            @Param("search") String search,
            Pageable pageable
    );



    @Query(
            value = """
        SELECT *
        FROM kyntra_auth.tenants t
        WHERE (:tenantStatus IS NULL OR t.status = :tenantStatus)
          AND (:search IS NULL OR LOWER(t.tenant_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM kyntra_auth.tenants t
        WHERE (:tenantStatus IS NULL OR t.status = :tenantStatus)
          AND (:search IS NULL OR LOWER(t.tenant_name) LIKE CONCAT('%', LOWER(:search), '%'))
        """,
            nativeQuery = true
    )
    List<Tenants> searchUserAndTenantsByList(
            @Param("tenantStatus") String tenantStatus,
            @Param("search") String search
    );
}


