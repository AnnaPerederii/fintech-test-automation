package e2e;

import com.codeborne.selenide.Selenide;
import models.payment.createpage.CreatePaymentPageRq;
import org.junit.jupiter.api.*;
import steps.api.AlternativePaymentMethodsSteps;
import steps.api.PaymentPageCreationSteps;
import steps.ui.PaymentPageSteps;

import static org.assertj.core.api.Assertions.assertThat;

public class PaymentPageE2ETests {
    PaymentPageCreationSteps paymentPageCreationSteps = new PaymentPageCreationSteps();
    AlternativePaymentMethodsSteps alternativePaymentMethodsSteps = new AlternativePaymentMethodsSteps();
    PaymentPageSteps paymentPageSteps = new PaymentPageSteps();

    private String padeId;

    @Test
    @Order(1)
    @DisplayName("Create Payment Page, make a payment via UI and verify successful payment")
    void createPaymentPagePayForOrderAndVerifySuccessfulPayment() {
        // Test steps:
        // 1. Create Payment Page
        // 2. Pay for order
        // 3. Verify successsful payment
        // 4. Verify 'Successful payment' page
        var order = CreatePaymentPageRq.getDefaultOrder(); // based on documentation example
        var paymentPageResponse = paymentPageCreationSteps.createPaymentPage(order);

        padeId = paymentPageResponse.getId();
        var url = paymentPageResponse.getUrl();

        paymentPageSteps.openPaymentPage(url);
        paymentPageSteps.makeSuccessfullPayment();

    }

    @Test
    @Order(2)
    @DisplayName("Create Payment Page and Verify Successful Payment")
    void createPaymentPageAndVerifySuccessfulPaymentAndOrderState() {
        String orderId = "order_example";
        var orderDetails = alternativePaymentMethodsSteps.getOrderStatus(orderId);
        assertThat(orderDetails.getOrder()).isNotNull();
    }

    @AfterEach
    void deactivatePaymentPage() {
        // deactivate payment page
        if (padeId != null) {
            assertThat(paymentPageCreationSteps.deactivatePaymentPage(padeId).getStatus())
                    .withFailMessage(String.format("Page %s wasn't deactivated", padeId))
                    .isEqualTo("ok");
            ;
        }
    }

    @AfterEach
    public void closeBrowser() {
        Selenide.closeWebDriver();
    }
}
