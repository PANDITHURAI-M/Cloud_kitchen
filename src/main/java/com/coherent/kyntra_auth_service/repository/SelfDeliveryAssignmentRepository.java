package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.SelfDeliveryAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SelfDeliveryAssignmentRepository extends JpaRepository<SelfDeliveryAssignment,Long> {
    Optional<SelfDeliveryAssignment> findByIdAndIsActiveTrue(Long id);


    Page<SelfDeliveryAssignment> findAllByIsActiveTrue(Pageable pageable);


    @Query(value = " select * from kyntra_auth.self_delivery_assignment sa " +
            "where sa.is_active = true and (lower(sa.current_status) like concat('%' ,lower(:search) ,'%')) ",nativeQuery = true)
    Page<SelfDeliveryAssignment> searchSelfDeliveryAssignment(String search, Pageable pageable);
}
