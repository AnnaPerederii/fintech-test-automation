package steps.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import controllers.AlternativePaymentMethodsController;
import framework.ConfigurationManager;
import models.alternativepaymentmethods.orderstatus.OrderStatusRq;
import models.alternativepaymentmethods.orderstatus.response.OrderStatusRs;

import java.util.Map;

public class AlternativePaymentMethodsSteps extends BaseApiSteps {

    AlternativePaymentMethodsController alternativePaymentMethodsController = new AlternativePaymentMethodsController();

    public OrderStatusRs getOrderStatus(String orderId) {
        var orderStatusRq = OrderStatusRq.builder()
                .order_id(orderId)
                .build();
//        var headers = generateAuthHeaders(orderStatusRq);

        var publicKey = ConfigurationManager.getConfiguration().publicKey();
        var secretKey = ConfigurationManager.getConfiguration().privateKey();

        String requestBodyJson;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            requestBodyJson = objectMapper.writeValueAsString(orderStatusRq);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }

        String signature = SignatureGenerator.generateSignature(publicKey, requestBodyJson, secretKey);

        var headers = Map.of(
                "merchant", publicKey,
                "signature", signature
        );

        return alternativePaymentMethodsController.getOrderStatus(orderStatusRq, headers)
                .statusCode(200)
                .extract()
                .as(OrderStatusRs.class);
    }

}
