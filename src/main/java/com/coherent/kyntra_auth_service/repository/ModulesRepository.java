package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.Modules;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ModulesRepository extends JpaRepository<Modules,Long> {
    Optional<Modules> findByIdAndIsActiveTrue(long id);
}
