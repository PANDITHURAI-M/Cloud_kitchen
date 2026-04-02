package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.AggregatorDeliveryAssignment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface AggregatorDeliveryAssignmentRepository extends JpaRepository<AggregatorDeliveryAssignment,Long> {
    Optional<AggregatorDeliveryAssignment> findByIdAndIsActiveTrue(Long id);

    Page<AggregatorDeliveryAssignment> findAllByAndIsActiveTrue(Pageable pageable);


    @Query(value = "SELECT * FROM kyntra_auth.aggregator_delivery_assignment ad " +
            " WHERE ad.is_active = true " +
            "AND (LOWER(ad.rider_name) LIKE CONCAT('%' ,LOWER(:search), '%')) ", nativeQuery = true)
    Page<AggregatorDeliveryAssignment> searchActiveAssignments(@Param("search") String search, Pageable pageable);

}
