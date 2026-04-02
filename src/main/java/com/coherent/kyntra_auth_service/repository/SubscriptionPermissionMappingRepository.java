package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.SubscriptionPermissionMapping;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SubscriptionPermissionMappingRepository extends JpaRepository<SubscriptionPermissionMapping,Long> {

    Optional<SubscriptionPermissionMapping> findByIdAndIsDeletedFalse(long id);

    @Query(
            value = "SELECT * FROM subscription_permission_mapping where is_deleted = false ",
            nativeQuery = true
    )
    Page<SubscriptionPermissionMapping> findAllAndIsDeletedFalse(Pageable pageable);
}
