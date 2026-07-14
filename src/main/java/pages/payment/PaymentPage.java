package pages.payment;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.interactable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class PaymentPage {

    private final SelenideElement CARD_PAYMENT_FORM = $x("//form[@class='CardForm_root__TkLnm']");
    private final SelenideElement CARD_NUMBER_INPUT = $x("//input[@name='cardNumber']");
    private final SelenideElement CARD_EXPIRY_INPUT = $x("//input[@name='cardExpiryDate']");
    private final SelenideElement CARD_CVV_INPUT = $x("//input[@name='cardCvv']");
    private final SelenideElement TERMS_CHECKBOX = $x("//div[@class='TermsAndConditions_checkbox__jLPJ1 TermsAndConditions_checked__NZyIM']");
    private final SelenideElement SUBMIT_BUTTON = $x("//button[@data-testid='submit']");

    private final SelenideElement SWITCH_TO_ENGLISH_BUTTON = $x("//button[@data-testid='language-switcher-eng']");


    public void waitForPaymentFormIsVisible() {
        CARD_PAYMENT_FORM.shouldBe(visible, Duration.ofSeconds(10));
    }

    public void enterCardDetailsAndSubmit() {
        CARD_NUMBER_INPUT.shouldBe(interactable).setValue("4067429974719265");
        CARD_EXPIRY_INPUT.shouldBe(interactable).setValue("03/30");
        CARD_CVV_INPUT.shouldBe(interactable).setValue("123");
        if (!TERMS_CHECKBOX.shouldBe(visible).getAttribute("aria-checked").equals("true")) {
            TERMS_CHECKBOX.shouldBe(visible).click();
        }
        SUBMIT_BUTTON.shouldBe(interactable).click();
    }

    public void switchToEnglish() {
        SWITCH_TO_ENGLISH_BUTTON.shouldBe(interactable).click();
    }


}
