package controllers;

import framework.ApiClient;
import framework.ConfigurationManager;
import io.restassured.response.ValidatableResponse;
import models.cardpayments.orderstatus.OrderStatusRq;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class CardPaymentController extends ApiClient {
    private final String ORDER_STATUS_ENDPOINT = "/status";

    @Override
    protected String getBaseUrl() {
        return ConfigurationManager.getConfiguration().paySolidgateUrl();
    }

    public ValidatableResponse getOrderStatus(OrderStatusRq orderStatusRq, Map<String,?> headers) {
        return given()
                .spec(buildRequestSpec())
                .headers(headers)
                .body(orderStatusRq)
                .post(ORDER_STATUS_ENDPOINT)
                .then();
    }
}
