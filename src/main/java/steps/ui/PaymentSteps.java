package steps.ui;

import com.codeborne.selenide.Configuration;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.payment.PaymentPage;
import pages.payment.SuccessPaymentPage;

import static com.codeborne.selenide.Selenide.open;

public class PaymentSteps {
    PaymentPage paymentPage = new PaymentPage();
    SuccessPaymentPage successPaymentPage = new SuccessPaymentPage();

    public PaymentSteps openPaymentPage(String url) {
        var options = new ChromeOptions();
        Configuration.browserCapabilities = options;
        open(url);
        return this;
    }

    public PaymentSteps switchToEnglishLanguage() {
        paymentPage.switchToEnglish();
        return this;
    }

    public PaymentSteps makeSuccessfullPayment() {
        paymentPage.waitForPaymentFormIsVisible();
        paymentPage.enterCardDetailsAndSubmit();
        return this;
    }

    public String waitForSuccessPageAndGetText() {
        successPaymentPage.waitForSuccessIconIsVisible();
        return successPaymentPage.getSuccessMessage();
    }

    public String getOrderPriceFromPaymentPage() {
        return successPaymentPage.getPriceOrder();
    }
}
