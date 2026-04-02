package com.coherent.kyntra_auth_service.shared.lib.customannotations;



import javax.naming.LimitExceededException;
import java.io.IOException;

public interface FeaturePolicyHandler {

    boolean supports(String featureCode);

    void validate(FeatureContext context) throws IOException, LimitExceededException;

}
