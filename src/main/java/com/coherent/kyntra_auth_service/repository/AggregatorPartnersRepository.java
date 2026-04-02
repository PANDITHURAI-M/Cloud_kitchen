package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.AggregatorPartners;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AggregatorPartnersRepository extends JpaRepository<AggregatorPartners,Long> {
    Optional<AggregatorPartners> findByIdAndIsActiveTrue(Long id);


    Page<AggregatorPartners> findAllByAndIsActiveTrue(Pageable pageable);


    @Query(value = "select * from kyntra_auth.aggregator_partners ap " +
            "where ap.is_active =  true " +
            "and (lower(ap.name) like concat('%' ,lower(:search), '%')) ",nativeQuery = true)
    Page<AggregatorPartners> searchAggregatorPartners(String search, Pageable pageable);
}
