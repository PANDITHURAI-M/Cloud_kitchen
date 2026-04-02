package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.Roles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Roles,Long> {

    Optional<Roles> findByIdAndIsActiveTrue(Long id);

    Optional<Roles> findByRoleCode(String admin);

    @Override
    Page<Roles> findAll(Pageable pageable);

    @Query(
            value = "select * from kyntra_auth.roles where role_code like :search "
            ,countQuery =  "select count(*) from kyntra_auth.roles where role_code like:search "
            ,nativeQuery = true
    )
    Page<Roles> findBySearch(Pageable pageable,String search);

    @Query(
            value = "select( select count(*) from kyntra_auth.roles ) as totalCount, " +
                    "(select count(*) from kyntra_auth.roles where is_active = true) as activeCount, " +
                    "(select count(*) from kyntra_auth.roles where is_active = false) as inActiveCount "
            , nativeQuery = true
    )
    Object findCounts();
}
