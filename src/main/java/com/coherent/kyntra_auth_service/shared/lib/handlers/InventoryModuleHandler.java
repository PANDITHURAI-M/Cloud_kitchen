package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import org.springframework.stereotype.Service;

import java.io.IOException;

@FeaturePolicyHandlerType("INVENTORY_MODULE")
@Service
public class  InventoryModuleHandler implements FeaturePolicyHandler {
    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals("INVENTORY_MODULE");
    }

    @Override
    public void validate(FeatureContext context) throws IOException {

        boolean isAllowed = Boolean.parseBoolean(context.getLimitValue());

        if(!isAllowed){
            context.getResponse().sendError(CommonConstants.NOT_ALLOWED,"Not Allowed to Access this Feature...");
        }


    }
}
