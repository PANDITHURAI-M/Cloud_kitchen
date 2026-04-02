package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.SubscriptionPlans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlans,Long> {
    Optional<SubscriptionPlans> findByIdAndIsDeletedFalse(Long subscriptionPlanId);

    @Query(value = "select(select count(*) from kyntra_auth.subscription_plans ) as totalCount , " +
            "(select count(*) from kyntra_auth.subscription_plans where is_active = true )as activeCount , " +
            "(select count(*) from kyntra_auth.client_subscription_plan_mapping ) as subscribersCount , " +
            "(select sum(s.price_per_month) from kyntra_auth.client_subscription_plan_mapping c join kyntra_auth.subscription_plans s on s.plan_id = c.subscription_plan_id ) as monthlyRevenue  ",
            nativeQuery = true
    )
    Object findSubscriptionCounts();
}
