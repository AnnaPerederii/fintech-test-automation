package steps.api;

import controllers.PaymentPageController;
import models.payment.createpage.CreatePageRs;
import models.payment.createpage.CreatePaymentPageRq;
import models.payment.deactivatepage.DeactivatePageRq;
import models.payment.deactivatepage.DeactivatePageRs;

public class PaymentPageCreationSteps extends BaseApiSteps {

    PaymentPageController paymentPageController = new PaymentPageController();

    public CreatePageRs createPaymentPage(CreatePaymentPageRq createPaymentPageRq) {
        var headers = generateAuthHeaders(createPaymentPageRq);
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
