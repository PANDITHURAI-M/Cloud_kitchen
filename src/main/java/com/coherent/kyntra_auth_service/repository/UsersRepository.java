package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.Users;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users,Long> {

    Optional<Users> findByEmail(String email);

    Optional<Users> findByIdAndIsActiveTrue(Long userId);


    Page<Users> findAllByIsActiveTrue(Pageable pageable);

    @Query(
            value = "select * from kyntra_auth.users u " +
                    "where u.is_active = true " +
                    "and lower(u.first_name) like concat('%', lower(:search), '%')",
            nativeQuery = true
    )
    Page<Users> searchUser(@Param("search") String search, Pageable pageable);


}
