package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType(CommonConstants.RESOURCE_BUCKET)
@Service
public class ResourceBucketHandler implements FeaturePolicyHandler {
    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals(CommonConstants.RESOURCE_BUCKET);
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {
        // write validation logic here
    }
}
