package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import com.coherent.kyntra_auth_service.model.ClientSubscriptionPlanMapping;
import com.coherent.kyntra_auth_service.model.SubscriptionFeatureMapping;
import com.coherent.kyntra_auth_service.exception.ClientNotFoundException;
import com.coherent.kyntra_auth_service.repository.ClientFeatureUsageRepository;
import com.coherent.kyntra_auth_service.repository.ClientRepository;
import com.coherent.kyntra_auth_service.repository.ClientSubscriptionPlanMappingRepository;
import com.coherent.kyntra_auth_service.repository.SubscriptionFeatureMappingRepository;
import com.coherent.kyntra_auth_service.service.FeatureLimitService;
import com.coherent.kyntra_auth_service.util.FeatureCheckResult;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureLimitServiceImpl implements FeatureLimitService {

    private final SubscriptionFeatureMappingRepository subscriptionFeatureMappingRepository;

    private final ClientSubscriptionPlanMappingRepository clientSubscriptionPlanMappingRepository;

    private final ClientRepository clientRepository;

    private final ClientFeatureUsageRepository clientFeatureUsageRepository;

    private final Logger log = LoggerFactory.getLogger(FeatureLimitServiceImpl.class);

    @Override
    public FeatureCheckResult checkFeature(Long clientId) {

        log.info("Check Feature Method Started...");

        if(clientId==null){
            log.error("Client must not be null");
            throw new ClientNotFoundException("Client must not be null");
        }

       ClientSubscriptionPlanMapping clientSubscriptionPlanMapping= clientSubscriptionPlanMappingRepository.findByClientId_Id(clientId).orElse(null);

        if(clientSubscriptionPlanMapping==null){
            log.error("Client Subscription Plan not found");
            throw new ClientNotFoundException("Client Subscription Plan not found");
        }

        //Returns List --
        SubscriptionFeatureMapping subscriptionFeatureMapping = subscriptionFeatureMappingRepository.findBySubscriptionPlanId(clientSubscriptionPlanMapping.getSubscriptionPlanId()).orElse(null);

        if(subscriptionFeatureMapping==null){
            log.error("Feature is not mapped for this Subscription plan");
            return FeatureCheckResult.deny("Feature is not mapped for this Subscription plan");
        }

        if(Boolean.FALSE == subscriptionFeatureMapping.getIsEnabled()){
            log.error("Feature is disabled in your plan");
            return FeatureCheckResult.deny("Feature is disabled in your plan");
        }

        if(subscriptionFeatureMapping.getFeatureLimitValue()!=null){
            boolean limitExceeded = checkLimit(clientId,subscriptionFeatureMapping);

            if(limitExceeded){
                log.info("Feature Limit Exceeded : ");
                return FeatureCheckResult.deny("Feature Limit Exceeded : ");
            }
        }
        log.info("Check Feature Method Ended...");
        return FeatureCheckResult.allow();
    }

    @Override
    public boolean checkLimit(Long clientId, SubscriptionFeatureMapping mapping) {

        log.info("Check Limit Method Started...");

        String limitValue = mapping.getFeatureLimitValue();

        int limit = Integer.parseInt(limitValue);

       int used = countUsage(clientId);

       log.info("Check Limit Method Ended...");

       return used>=limit;

    }

    @Override
    public int countUsage(Long clientId) {

        log.info("Count usage method Started...");

        ClientFeatureUsage dbFeatureUsage =  clientFeatureUsageRepository.findByClientId(clientId).orElseThrow(()->new ClientNotFoundException("Client Not Found"));

        log.info("Count Usage Method Ended...");
        return dbFeatureUsage.getUsageCount();
    }
}
