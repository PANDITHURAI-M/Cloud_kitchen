package com.coherent.kyntra_auth_service.shared.lib.handlers;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeatureContext;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandler;
import com.coherent.kyntra_auth_service.shared.lib.customannotations.FeaturePolicyHandlerType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import javax.naming.LimitExceededException;
import java.io.IOException;
import java.time.LocalTime;

@FeaturePolicyHandlerType(CommonConstants.SEASONAL_PROMO)
@Service
public class SeasonalPromoHandler implements FeaturePolicyHandler {
    @Override
    public boolean supports(String featureCode) {
        return featureCode.equals(CommonConstants.SEASONAL_PROMO);
    }

    @Override
    public void validate(FeatureContext context) throws IOException, LimitExceededException {


        JsonNode json = new ObjectMapper().readTree(context.getLimitValue());
        LocalTime start = LocalTime.parse(json.get("start").asText());
        LocalTime end = LocalTime.parse(json.get("end").asText());

        LocalTime now = LocalTime.now();
        if(! now.isAfter(start) && now.isBefore(end)){
            throw new LimitExceededException(CommonConstants.SEASONAL_PROMO_EXCEEDED);
        }
    }
}
