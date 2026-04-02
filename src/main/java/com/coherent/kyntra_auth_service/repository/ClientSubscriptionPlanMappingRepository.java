package com.coherent.kyntra_auth_service.repository;


import com.coherent.kyntra_auth_service.dto.ClientSubscription;
import com.coherent.kyntra_auth_service.model.ClientSubscriptionPlanMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientSubscriptionPlanMappingRepository extends JpaRepository<ClientSubscriptionPlanMapping,Long> {

    Optional<ClientSubscriptionPlanMapping> findByClientId_Id(long clientId);
    @Query(value = "SELECT a.subscription_plan_id,b.feature_limit_value,a.client_id,b.feature_flag_id  FROM kyntra_auth.client_subscription_plan_mapping as a  join kyntra_auth.subscription_feature_mapping as b on a.subscription_plan_id=b.subscription_plan_id ",nativeQuery = true)
    List<ClientSubscription> findAllClientSubscription();

}
