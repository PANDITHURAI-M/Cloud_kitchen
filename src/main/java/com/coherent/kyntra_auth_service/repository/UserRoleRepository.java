package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.RolePermissions;
import com.coherent.kyntra_auth_service.model.UserRole;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository< @NonNull UserRole,@NonNull Long> {


    @Query(value = "select * from user_roles where user_id = :userId", nativeQuery = true)
    List<UserRole> findByUserId( Long userId);

    @Query(value = "select * from user_roles where tenant_id=:tenantId ", nativeQuery = true)
    List<UserRole> findByTenantId(long tenantId);

    @Query( value="select * from user_roles where user_id=:userId and client_id=:clientId and tenant_id=:tenantId " ,nativeQuery = true
    )
    Optional<UserRole> findByUserIdAndTenantIdAndClientId(long userId ,long clientId, long tenantId);


    @Query("""
SELECT DISTINCT ur FROM UserRole ur
JOIN FETCH ur.role r
JOIN FETCH r.rolePermissions rp
WHERE ur.user.id = :userId
""")
    List<UserRole> findUserWithRoles(Long userId);




    @Query("""
SELECT DISTINCT rp FROM RolePermissions rp
JOIN FETCH rp.permissions
WHERE rp.role.id IN :roleIds
""")
    List<RolePermissions> findPermissionsByRoleIds(List<Long> roleIds);


    @Query(
            value = """
        SELECT ur.*
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :clientRoleId
         AND u.is_active = true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.email)      LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :clientRoleId
        AND u.is_active=true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.email)      LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            nativeQuery = true
    )
    Page<UserRole>  findUser(
            @Param("clientRoleId") Long clientRoleId,
            @Param("search") String search,
            @Param("status") String status,
            Pageable pageable
    );



    @Query(
            value = """
        SELECT ur.*
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :tenantRoleId
         AND u.is_active = true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.email)      LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :tenantRoleId
        AND u.is_active=true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.email)      LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            nativeQuery = true
    )
    Page<UserRole> findUserTenant(
            @Param("tenantRoleId") Long tenantRoleId,
            @Param("search") String search,
            @Param("status") String status,
            Pageable pageable
    );



    @Query(
            value = """
        SELECT ur.*
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :clientRoleId
        AND u.is_active=true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            nativeQuery = true
    )
    List<UserRole> searchUserAndClientsByList(
            @Param("clientRoleId") Long clientRoleId,
            @Param("search") String search,
            @Param("status") String status
    );


    @Query(
            value = """
        SELECT ur.*
        FROM user_roles ur
        JOIN users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :tenantRoleId
         AND u.is_active = true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name)  LIKE CONCAT('%', LOWER(:search), '%')
          )
          AND (
                :status IS NULL
                OR :status = ''
                OR LOWER(u.status) = LOWER(:status)
          )
        """,
            nativeQuery = true
    )
    List<UserRole> searchUserAndTenantsByList(
            @Param("tenantRoleId") Long tenantRoleId,
            @Param("search") String search,
            @Param("status") String status
    );



    @Query(
            value = """
        SELECT
            /* 1. clientCount */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             WHERE ur.role_id = 3),

            /* 2. totalTenantCount */
                        (SELECT COUNT(DISTINCT ur.user_id)
                         FROM user_roles ur
                         WHERE ur.role_id = 2),
       
            /* 3. staffCount */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             WHERE ur.role_id = 4),

            /* 4. suspendedCount (overall) */
            (SELECT COUNT(*)
             FROM users u
             WHERE LOWER(u.status) = 'suspended'),

            /* 5. activeClient */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 3 AND LOWER(u.status) = 'active'),

            /* 6. inactiveClient */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 3 AND LOWER(u.status) = 'inactive'),

            /* 7. suspendedClient */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 3 AND LOWER(u.status) = 'suspended'),

            /* 8. activeTenant */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 2 AND LOWER(u.status) = 'active'),

            /* 9. inActiveTenant */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 2 AND LOWER(u.status) = 'inactive'),

            /* 10. suspendedTenant */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 2 AND LOWER(u.status) = 'suspended'),


            /* 11. activeStaff */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 4 AND LOWER(u.status) = 'active'),

            /* 12. inActiveStaff */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 4 AND LOWER(u.status) = 'inactive'),

            /* 13. suspendedStaff */
            (SELECT COUNT(DISTINCT ur.user_id)
             FROM user_roles ur
             JOIN users u ON u.user_id = ur.user_id
             WHERE ur.role_id = 4 AND LOWER(u.status) = 'suspended')
        """,
            nativeQuery = true
    )
    Object getDashboardCounts();



    @Query(
            value = """
        SELECT ur.*
        FROM kyntra_auth.user_roles ur
        JOIN kyntra_auth.users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :staffRoleId
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name) LIKE CONCAT('%', LOWER(:search), '%')
              )
          AND (
                :status IS NULL
                OR LOWER(u.status) = LOWER(:status)
              )
        """,
            countQuery = """
        SELECT COUNT(*)
        FROM kyntra_auth.user_roles ur
        JOIN kyntra_auth.users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :staffRoleId
        AND u.is_active=true
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE CONCAT('%', LOWER(:search), '%')
                OR LOWER(u.last_name) LIKE CONCAT('%', LOWER(:search), '%')
              )
          AND (
                :status IS NULL
                OR LOWER(u.status) = LOWER(:status)
              )
        """,
            nativeQuery = true
    )
    Page<UserRole> findStaffUsers(
            @Param("staffRoleId") Long staffRoleId,
            @Param("search") String search,
            @Param("status") String status,
            Pageable pageable
    );




    @Query(
            value = """
        SELECT ur.*
        FROM kyntra_auth.user_roles ur
        JOIN kyntra_auth.users u ON u.user_id = ur.user_id
        WHERE ur.role_id = :staffRoleId
          AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.first_name) LIKE '%' || LOWER(:search) || '%'
                OR LOWER(u.last_name)  LIKE '%' || LOWER(:search) || '%'
              )
          AND (
                :status IS NULL
                OR LOWER(u.status) = LOWER(:status)
              )
        """,
            nativeQuery = true
    )
    List<UserRole> searchUserAndStaffByList(
            @Param("staffRoleId") Long staffRoleId,
            @Param("search") String search,
            @Param("status") String status
    );


}
