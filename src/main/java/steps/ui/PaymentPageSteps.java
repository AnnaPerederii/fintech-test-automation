package steps.ui;

import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.payment.PaymentPage;

import static com.codeborne.selenide.Selenide.open;

public class PaymentPageSteps {
    PaymentPage paymentPage = new PaymentPage();

    public void openPaymentPage(String url) {
        var options = new ChromeOptions();
        Configuration.browserCapabilities = options;
        open(url);
    }

    public void makeSuccessfullPayment() {
        paymentPage.waitForPaymentFormIsVisible();
        paymentPage.enterCardDetailsAndSubmit();

    }
}
