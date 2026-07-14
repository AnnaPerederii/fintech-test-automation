package steps.api;

import controllers.CardPaymentController;
import models.cardpayments.orderstatus.OrderStatusRq;
import models.cardpayments.orderstatus.response.OrderStatusRs;

public class CardPaymentSteps extends BaseApiSteps {

    CardPaymentController cardPaymentController = new CardPaymentController();

    public OrderStatusRs getOrderStatus(String orderId) {
        var orderStatusRq = OrderStatusRq.builder()
                .order_id(orderId)
                .build();
        var headers = generateAuthHeaders(orderStatusRq);

        return cardPaymentController.getOrderStatus(orderStatusRq, headers)
                .statusCode(200)
                .extract()
                .as(OrderStatusRs.class);
    }

}
