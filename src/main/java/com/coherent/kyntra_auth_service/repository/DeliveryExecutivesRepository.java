package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.DeliveryExecutives;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface DeliveryExecutivesRepository extends JpaRepository<DeliveryExecutives,Long> {
    Optional<DeliveryExecutives> findByIdAndIsActiveTrue(Long id);

    Page<DeliveryExecutives> findAllByAndIsActiveTrue(Pageable pageable);

    @Query(value = """
    SELECT * FROM kyntra_auth.delivery_executives de
    WHERE de.is_active = true
      AND (
           LOWER(de.vehicle_number) LIKE CONCAT('%', LOWER(:search), '%')
      )
    """,
            nativeQuery = true)
    Page<DeliveryExecutives> searchDeliveryExecutives( String search, Pageable pageable);
}
