package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType(CommonConstants.ALLOWED_AGGREGATORS)
public class AllowedAggregators implements FeaturePolicyHandler {


    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals(CommonConstants.ALLOWED_AGGREGATORS);
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {
        //Write Code Here

    }
}
