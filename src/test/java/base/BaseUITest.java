package base;

import com.codeborne.selenide.Selenide;
import framework.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import java.util.TimeZone;

public class BaseUITest {

    @BeforeAll
    public static void beforeAll() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        WebDriverManager.setupDriver();
    }

    @AfterEach
    public void closeBrowser() {
        Selenide.closeWebDriver();
    }
}
