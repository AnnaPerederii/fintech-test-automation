package framework;
import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:env",
        "system:properties",
        "classpath:local.properties",
        "classpath:general.properties"
})
public interface Configuration extends Config {

    @Config.Key("public.key")
    String publicKey();

    @Config.Key("private.key")
    String privateKey();

    @Config.Key("payment.page.url")
    String paymentPageUrl();

    @Config.Key("pay.solidgate.url")
    String paySolidgateUrl();

    @Config.Key("browser.name")
    String browserName();

    @Config.Key("browser.version")
    String browserVersion();

    @Config.Key("headless")
    boolean headless();

}

