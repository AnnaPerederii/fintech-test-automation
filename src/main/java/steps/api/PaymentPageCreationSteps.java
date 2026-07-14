package steps.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import controllers.PaymentPageController;
import framework.ConfigurationManager;
import models.payment.createpage.CreatePageRs;
import models.payment.createpage.CreatePaymentPageRq;
import models.payment.deactivatepage.DeactivatePageRq;
import models.payment.deactivatepage.DeactivatePageRs;

import java.util.Map;

public class PaymentPageCreationSteps extends BaseApiSteps {

    PaymentPageController paymentPageController = new PaymentPageController();

    public CreatePageRs createPaymentPage(CreatePaymentPageRq createPaymentPageRq) {
        var publicKey = ConfigurationManager.getConfiguration().publicKey();
        var secretKey = ConfigurationManager.getConfiguration().privateKey();
        String signature;
        try {
            var objectMapper = new ObjectMapper();
            var createPaymentPageRqJson = objectMapper.writeValueAsString(createPaymentPageRq);
            signature = SignatureGenerator.generateSignature(publicKey, createPaymentPageRqJson, secretKey);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        var headers = Map.of(
                "merchant", publicKey,
                "signature", signature
        );
        return paymentPageController.createPaymentPagePOST(createPaymentPageRq, headers)
                .statusCode(200)
                .extract()
                .as(CreatePageRs.class);
    }

    public DeactivatePageRs deactivatePaymentPage(String pageId) {
        DeactivatePageRq deactivatePageRq = DeactivatePageRq.builder().id(pageId).build();
        var headers = generateAuthHeaders(deactivatePageRq);

        return paymentPageController.deactivatePaymentPagePOST(deactivatePageRq, headers)
                .statusCode(200)
                .extract()
                .as(DeactivatePageRs.class);
    }

}
