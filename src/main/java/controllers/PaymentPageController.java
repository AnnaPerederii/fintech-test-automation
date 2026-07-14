package controllers;

import framework.ApiClient;
import framework.ConfigurationManager;
import io.restassured.response.ValidatableResponse;
import models.payment.createpage.CreatePaymentPageRq;
import models.payment.deactivatepage.DeactivatePageRq;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class PaymentPageController extends ApiClient {
    private final String INIT_PAYMENT_PAGE_ENDPOINT = "/init";
    private final String DEACTIVATE_PAYMENT_PAGE_ENDPOINT = "/deactivate";

    @Override
    protected String getBaseUrl() {
        return ConfigurationManager.getConfiguration().paymentPageUrl();
    }

    public ValidatableResponse createPaymentPagePOST(CreatePaymentPageRq requestBody, Map<String,?> headers) {
        return given()
                .spec(buildRequestSpec())
                .headers(headers)
                .body(requestBody)
                .post(INIT_PAYMENT_PAGE_ENDPOINT)
                .then();
    }

    public ValidatableResponse deactivatePaymentPagePOST(DeactivatePageRq requestBody, Map<String,?> headers) {
        return given()
                .spec(buildRequestSpec())
                .headers(headers)
                .body(requestBody)
                .post(DEACTIVATE_PAYMENT_PAGE_ENDPOINT)
                .then();
    }
}
