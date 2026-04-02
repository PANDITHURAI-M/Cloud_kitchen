package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.ApiFeatureMapping;
import com.coherent.kyntra_auth_service.model.Permissions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApiFeatureMappingRepository extends JpaRepository<ApiFeatureMapping,Long> {


    @Query(
            value = "select * from api_feature_mapping where permission_id=:permissionId and feature_flag_id=:flagId ",
            nativeQuery = true
    )
    Optional<ApiFeatureMapping> findByFeatureFlagIdAndPermissionId(long flagId, long permissionId);

    Optional<ApiFeatureMapping> findByPermissionId(Permissions permissionId);
}
