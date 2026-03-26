import io.appium.java_client.AppiumDriver;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.remote.DesiredCapabilities;
import screens.AlchemyScreen;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class AlchemyScreenTest {

    protected AppiumDriver driver;

    @BeforeEach
    @SneakyThrows
    public void setUp() {
        log.info("Driver: initializing before test");
        driver = Initializer.getDriver(getDesiredCapabilities());
        Thread.sleep(2000);
        log.info("Starting tests...");
    }

    @AfterEach
    public void teatDown() {
        log.info("Driver: closing after test\n");
        Initializer.quitDriver();
    }

    @Test
    @DisplayName("Watch ads and receive hints")
    public void watchAdsAndGetHintsTest() {
        AlchemyScreen alchemyScreen = new AlchemyScreen(driver);
        Double hintsQuantity = alchemyScreen
                .tapPlayButton()
                .tapHintsButton()
                .tapWatchAdsButton()
                .getQuantityOfHints();
        assertEquals(4, hintsQuantity);
    }

    //todo в супер-класс
    static Properties config = new Properties();
    static {
        try (InputStream input = Initializer.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                log.error("Unable to find config.properties");
            }
            config.load(input);
        } catch (IOException e) {
            log.error("Failed to load configuration", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    private static DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:deviceName", config.getProperty("device.name"));
        capabilities.setCapability("appium:platformName", config.getProperty("platform.name"));
        capabilities.setCapability("appium:appPackage", config.getProperty("alchemy.app.package"));
        capabilities.setCapability("appium:appActivity", config.getProperty("alchemy.app.activity"));
        capabilities.setCapability("appium:automationName", config.getProperty("automation.name"));
        capabilities.setCapability("appium:newCommandTimeout", config.getProperty("new.command.timeout"));
        return capabilities;
    }
}
