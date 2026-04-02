package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.enums.FeatureCode;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import com.coherent.kyntra_auth_service.repository.ClientFeatureUsageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType(CommonConstants.MAX_OUTLETS)
@Service
public class MaxOutletPolicyHandler implements FeaturePolicyHandler {

    private final ClientFeatureUsageRepository  clientFeatureUsageRepository;

    private final Logger log = LoggerFactory.getLogger(MaxOutletPolicyHandler.class);

    public MaxOutletPolicyHandler(ClientFeatureUsageRepository clientFeatureUsageRepository) {
        this.clientFeatureUsageRepository = clientFeatureUsageRepository;
    }


    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals(FeatureCode.MAX_OUTLETS.getValue());
    }

    @Override
    public void  validate(FeatureContext context) throws IOException, LimitExceededException {

        log.info("MAX-OUTLETS Validation Method Started ");
        ClientFeatureUsage clientFeatureUsage = clientFeatureUsageRepository.findByClientIdAndFeatureId(context.getClientId(),context.getFeatureId())
                .orElseThrow(()->new NotFoundException(CommonConstants.CLIENT+CommonConstants.FEATURE+CommonConstants.NOT_FOUND));

       int usage = clientFeatureUsage.getUsageCount();

       int limitValue =Integer.parseInt(context.getLimitValue());

       log.info("Usage Value = {}",usage);
       log.info("Limit Value ={}",limitValue);

       if(usage>=limitValue){
           throw new LimitExceededException(CommonConstants.FEATURE_LIMIT_EXCEEDED+CommonConstants.PURCHASE_NEEDED);
       }
        log.info("MAX-OUTLETS Validation Method Ended ");

    }
}
