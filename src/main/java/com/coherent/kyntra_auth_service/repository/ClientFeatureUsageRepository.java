package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClientFeatureUsageRepository extends JpaRepository<ClientFeatureUsage,Long> {

    @Query(
            value="select * from client_feature_usage where client_id=:clientId and feature_flag_id=:featureId ",
            nativeQuery = true
    )
    Optional<ClientFeatureUsage> findByClientIdAndFeatureId(long clientId,long featureId);

    Optional<ClientFeatureUsage> findByClientId(Long clientId);
}
