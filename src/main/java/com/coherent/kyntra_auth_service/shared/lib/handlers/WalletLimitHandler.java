package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.enums.FeatureCode;
import com.coherent.kyntra_auth_service.exception.NotFoundException;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import com.coherent.kyntra_auth_service.model.ClientFeatureUsage;
import com.coherent.kyntra_auth_service.repository.ClientFeatureUsageRepository;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;

@FeaturePolicyHandlerType("WALLET_LIMIT")
@Service
public class WalletLimitHandler implements FeaturePolicyHandler {

    private final ClientFeatureUsageRepository clientFeatureUsageRepository;

    public WalletLimitHandler(ClientFeatureUsageRepository clientFeatureUsageRepository) {
        this.clientFeatureUsageRepository = clientFeatureUsageRepository;
    }

    @Override
    public boolean supports(String featureCode) {

        return featureCode.equals(FeatureCode.WALLET_LIMIT.getValue());
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {

        ClientFeatureUsage clientFeatureUsage = clientFeatureUsageRepository.findByClientIdAndFeatureId(context.getClientId(),context.getFeatureId())
                .orElseThrow(()->new NotFoundException("Client Feature"+ CommonConstants.NOT_FOUND));

        int limit =Integer.parseInt(context.getLimitValue());

        int usage = clientFeatureUsage.getUsageCount();

        if(usage>=limit){

            throw new LimitExceededException(CommonConstants.FEATURE_LIMIT_EXCEEDED+CommonConstants.PURCHASE_NEEDED);

        }
    }
}
