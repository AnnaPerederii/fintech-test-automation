package pages.payment;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$x;

public class SuccessPaymentPage {
    private final SelenideElement SUCCESS_ICON = $x("//div[@class='StatusSuccess_imageInner__P0Z2B']");
    private final SelenideElement SUCCESS_MESSAGE = $x("//h1[@data-testid='status-title']");
    private final SelenideElement PRICE_ORDER = $x("//div[@data-testId='status-order-price-header']//*[@data-testid='price_major']");

    public void waitForSuccessIconIsVisible() {
        SUCCESS_ICON.shouldBe(Condition.visible, Duration.ofSeconds(10));
    }

    public String getSuccessMessage() {
        return SUCCESS_MESSAGE.shouldBe(Condition.visible).getText();
    }

    public String getPriceOrder() {
        return PRICE_ORDER.shouldBe(Condition.exist).getText();
    }
}
