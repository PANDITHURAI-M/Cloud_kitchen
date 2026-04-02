package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import com.coherent.kyntra_auth_service.repository.ClientFeatureUsageRepository;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType("ORDER_VOLUME_LIMIT")
@Service
public class OrderVolumeLimitHandler implements FeaturePolicyHandler {
    private final ClientFeatureUsageRepository clientFeatureUsageRepository;

    public OrderVolumeLimitHandler(ClientFeatureUsageRepository clientFeatureUsageRepository) {
        this.clientFeatureUsageRepository = clientFeatureUsageRepository;
    }

    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals("ORDER_VOLUME_LIMIT");
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {

        ClientFeatureUsage dbClientFeatureUsage = clientFeatureUsageRepository.findByClientIdAndFeatureId(context.getClientId(), context.getFeatureId())
                .orElseThrow(()->new NotFoundException(CommonConstants.FEATURE_NOT_FOUND_FOR+CommonConstants.CLIENT_ID+context.getClientId()));

        int limit =Integer.parseInt(context.getLimitValue());

        int usage = dbClientFeatureUsage.getUsageCount();

       if(usage >=limit){
           throw new LimitExceededException("Client Usage Limit Exceeded ! ...");
       }

    }
}
