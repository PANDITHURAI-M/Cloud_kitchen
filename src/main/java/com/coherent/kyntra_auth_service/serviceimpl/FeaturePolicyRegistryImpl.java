package com.coherent.kyntra_auth_service.serviceimpl;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.exception.HandlerNotFoundException;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.service.FeaturePolicyRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeaturePolicyRegistryImpl implements FeaturePolicyRegistry {

    private final List<FeaturePolicyHandler> handlers;

    @Autowired
    public FeaturePolicyRegistryImpl(List<FeaturePolicyHandler> handlers) {
        this.handlers = handlers;
    }

    @Override
    public FeaturePolicyHandler getHandler(String featureCode) {

        return handlers.stream()
                .filter(h-> h.supports(featureCode))
                .findFirst()
                .orElseThrow(()->new HandlerNotFoundException(CommonConstants.HANDLER_NOT_FOUND+featureCode));
    }
}
