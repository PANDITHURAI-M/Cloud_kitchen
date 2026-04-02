package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.dto.ModulesDto;
import com.coherent.kyntra_auth_service.model.SubscriptionModuleMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionModuleMappingRepository extends JpaRepository<SubscriptionModuleMapping,Long> {

    Optional<SubscriptionModuleMapping> findByIdAndIsDeletedFalse(long id);

    @Query(
            value = "select * from kyntra_auth.subscription_module_mapping where subscription_plan_id=:id",
            nativeQuery = true
    )
    List<SubscriptionModuleMapping> findBySubscriptionPlanIdAndIsDeletedFalse(long id);

    @Query(
            value = "select m.module_id as moduleId,m.module_name as moduleName,m.module_code as moduleCode,m.description as description,m.created_at as createdAt, " +
                    "m.updated_at as updatedAt,m.created_by as createdBy ,m.updated_by as updatedBy,m.is_deleted as isDeleted from kyntra_auth.subscription_module_mapping s " +
                    "join kyntra_auth.modules m on s.module_id = m.module_id where  subscription_plan_id=:id ",
            nativeQuery = true
    )
    List<ModulesDto> findByModulesDtoBySubscriptionPlanIdAndIsDeletedFalse(long id);

}
