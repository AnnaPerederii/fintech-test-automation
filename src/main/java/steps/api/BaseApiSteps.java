package steps.api;

import framework.ConfigurationManager;
import utils.JsonUtils;

import java.util.Map;

public class BaseApiSteps {
    private final String MERCHANT_HEADER = "merchant";
    private final String SIGNATURE_HEADER = "signature";

    public Map<String,String> generateAuthHeaders(Object requestBody) {
        var publicKey = ConfigurationManager.getConfiguration().publicKey();
        var secretKey = ConfigurationManager.getConfiguration().privateKey();

        var requestBodyJson = JsonUtils.objectToJsonString(requestBody);

        String signature = SignatureGenerator.generateSignature(publicKey, requestBodyJson, secretKey);

        return Map.of(
                MERCHANT_HEADER, publicKey,
                SIGNATURE_HEADER, signature
        );
    }
}
