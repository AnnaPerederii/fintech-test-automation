package e2e;

import base.BaseUITest;
import enums.Currency;
import org.assertj.core.api.SoftAssertions;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.*;
import steps.api.CardPaymentSteps;
import steps.api.PaymentPageCreationSteps;
import steps.ui.PaymentSteps;

import java.util.concurrent.TimeUnit;

import static models.payment.createpage.CreatePaymentPageRq.getDefaultOrder;
import static org.assertj.core.api.Assertions.assertThat;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PaymentPageE2ETests extends BaseUITest {

    PaymentPageCreationSteps paymentPageCreationSteps = new PaymentPageCreationSteps();
    CardPaymentSteps cardPaymentSteps = new CardPaymentSteps();
    PaymentSteps paymentSteps = new PaymentSteps();

    private static String pageId;
    private static String orderId;
    private static String orderPrice;
    private static boolean paymentIsProcessed = false;

    @Test
    @Order(1)
    @DisplayName("Create Payment Page, make a payment via UI and verify successful payment")
    void createPaymentPagePayForOrderAndVerifySuccessfulPayment() {
        var order = getDefaultOrder();
        var paymentPageResponse = paymentPageCreationSteps.createPaymentPage(order);

        pageId = paymentPageResponse.getId();
        orderId = order.getOrder().getOrder_id();
        var url = paymentPageResponse.getUrl();

        var paymentMessage = paymentSteps.openPaymentPage(url)
                .switchToEnglishLanguage()
                .makeSuccessfullPayment()
                .waitForSuccessPageAndGetText();
        paymentIsProcessed = true;
        assertThat(paymentMessage)
                .withFailMessage(String.format("Payment wasn't successful for order %s, message is %s", orderId, paymentMessage))
                .contains("Payment successful!");
        orderPrice = paymentSteps.getOrderPriceFromPaymentPage();
    }

    @Test
    @Order(2)
    @DisplayName("Verify order status and compare payment details")
    void verifyOrderStatusAndComparePaymentDetails() {
        var orderDetails = cardPaymentSteps.getOrderStatus(orderId);
        var priceSplit = orderPrice.split("\\$");
        var currencyFromPaymentPage = Currency.valueOf(priceSplit[0]).getFullName();
        var amountFromPaymentPage = priceSplit[1];
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(orderDetails.getOrder()).isNotNull();
        softly.assertThat(orderDetails.getOrder().getCurrency())
                .isEqualTo(currencyFromPaymentPage);
        softly.assertThat(orderDetails.getOrder().getAmount())
                .isEqualTo(Integer.parseInt(amountFromPaymentPage.replace(".","")));
        softly.assertAll();

        Awaitility.await().atMost(1, TimeUnit.MINUTES)
                .pollInterval(5, TimeUnit.SECONDS)
                .pollDelay(0, TimeUnit.SECONDS)
                .untilAsserted(() -> {
                    var updatedOrderDetails = cardPaymentSteps.getOrderStatus(orderId);
                    var settleOperation = updatedOrderDetails.getTransactions().values()
                            .stream()
                            .filter(value -> value.getOperation().equals("settle"))
                            .toList();
                    assertThat(settleOperation.size())
                            .withFailMessage(String.format("Settle operation wasn't found for order %s", orderId))
                            .isGreaterThan(0);
                    assertThat(settleOperation.getFirst().getStatus())
                            .withFailMessage(String.format("Payment wasn't successful for order %s, status is %s", orderId, settleOperation.getFirst().getStatus()))
                            .isEqualTo("success");
                });
    }

    @AfterEach
    void deactivatePaymentPage() {
        // deactivate payment page if payment is not processed
        if (pageId != null && !paymentIsProcessed) {
            assertThat(paymentPageCreationSteps.deactivatePaymentPage(pageId).getStatus())
                    .withFailMessage(String.format("Page %s wasn't deactivated", pageId))
                    .isEqualTo("ok");
            pageId = null;
        }
    }
}
