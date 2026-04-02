package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.FeatureFlags;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface FeatureFlagRepository extends JpaRepository<FeatureFlags,Long> {
    Optional<FeatureFlags> findByIdAndIsActiveTrue(Long featureFlagId);

}
