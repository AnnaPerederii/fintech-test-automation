package framework;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.logging.Level;

public class WebDriverManager {

    public static void setupDriver() {
        com.codeborne.selenide.Configuration.browser = ConfigurationManager.getConfiguration().browserName();
        com.codeborne.selenide.Configuration.browserVersion = ConfigurationManager.getConfiguration().browserVersion();
        com.codeborne.selenide.Configuration.browserSize = "1920x1080";
        com.codeborne.selenide.Configuration.pageLoadTimeout = 30000;
        com.codeborne.selenide.Configuration.headless = ConfigurationManager.getConfiguration().headless();
        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable(LogType.PERFORMANCE, Level.ALL);
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(ConfigurationManager.getConfiguration().browserName());
        capabilities.setVersion(ConfigurationManager.getConfiguration().browserVersion());
        com.codeborne.selenide.Configuration.browserCapabilities = capabilities;
    }
}
