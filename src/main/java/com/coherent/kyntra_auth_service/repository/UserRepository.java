package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository< Users, Long> {

    Optional<Users> findByIdAndIsActiveTrue(Long userId);

    Optional<Users> findById(long id);
}
