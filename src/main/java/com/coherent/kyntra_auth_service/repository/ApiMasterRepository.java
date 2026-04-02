package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.ApiMaster;
import com.coherent.kyntra_auth_service.shared.lib.dto.ApiFeatureDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApiMasterRepository extends JpaRepository<ApiMaster,Long> {

    Optional<ApiMaster> findByApiPathAndMethod(String apiPath,String method);
    @Query(value = """
    SELECT DISTINCT
        a.permission_id AS permissionId,
        b.feature_flag_id AS featureFlagId,
        a.api_path AS apiPath,
        a.method AS method,
        c.feature_key AS featureKey,
        c.feature_data_type AS featureDataType
    FROM kyntra_auth.api_master a
    LEFT JOIN kyntra_auth.api_feature_mapping b
        ON a.permission_id = b.permission_id
    LEFT JOIN kyntra_auth.feature_flags c
        ON b.feature_flag_id = c.feature_flag_id
""", nativeQuery = true)
    List<ApiFeatureDTO> findAllFeatures();

}
