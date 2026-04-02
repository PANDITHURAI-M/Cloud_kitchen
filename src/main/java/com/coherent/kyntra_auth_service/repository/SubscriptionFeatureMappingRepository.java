package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.FeatureFlags;
import com.coherent.kyntra_auth_service.model.SubscriptionFeatureMapping;
import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionFeatureMappingRepository extends JpaRepository<SubscriptionFeatureMapping,Long> {

    Optional<SubscriptionFeatureMapping> findBySubscriptionPlanIdAndFeatureFlagId(SubscriptionPlans subscriptionPlanId, FeatureFlags featureFlagId);

    Optional<SubscriptionFeatureMapping> findBySubscriptionPlanId(SubscriptionPlans subscriptionId);

    @Query(value="select f.* from kyntra_auth.subscription_feature_mapping s join kyntra_auth.feature_flags f on s.feature_flag_id = f.feature_flag_id where subscription_plan_id=:id ",
            countQuery = "select count(*) from kyntra_auth.subscription_feature_mapping s join kyntra_auth.feature_flags f on s.feature_flag_id = f.feature_flag_id where subscription_plan_id=:id "
            ,nativeQuery = true)
    Page<FeatureFlags> findBySubscriptionPlanIdD(Long id, Pageable pageable);

    @Query(value="select (select count(*) from kyntra_auth.feature_flags )as totalCount ," +
            "(select count(*) from kyntra_auth.feature_flags where is_active=true ) as activeCount , " +
            "(select count(*) from kyntra_auth.feature_flags where is_active=false ) as inActiveCount , " +
            "(select count(*) from kyntra_auth.subscription_feature_mapping s join kyntra_auth.feature_flags f  on s.feature_flag_id = f.feature_flag_id where subscription_plan_id=:id ) as subFeatureCount  " ,
    nativeQuery = true)

    Object getFeatureFlagCount(long id);

    @Query("""
    select f
    from SubscriptionFeatureMapping s
    join s.featureFlagId f
    where s.subscriptionPlanId.id = :id
""")
    Page<FeatureFlags> findBySubscriptionPlanId(Long id, Pageable pageable);
}
