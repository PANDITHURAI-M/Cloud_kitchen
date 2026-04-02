package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType(CommonConstants.API_THROTTLE)
@Service
public class ApiThrottleHandler implements FeaturePolicyHandler {
    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals(CommonConstants.API_THROTTLE);
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {
 // write validate logic
    }
}
