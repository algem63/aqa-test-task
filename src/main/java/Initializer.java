import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Properties;

@Slf4j
public class Initializer {

    private static AppiumDriver driver;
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

    public static AppiumDriver getDriver(DesiredCapabilities capabilities) {
        if (driver == null) {
            try {
                URI appiumServerURI = new URI(config.getProperty("appium.server.url"));
                URL appiumServerURL = appiumServerURI.toURL();
                driver = new AndroidDriver(appiumServerURL, capabilities);
                log.info("Driver initialized succesfully!");
            } catch (URISyntaxException | MalformedURLException e) {
                log.error("Driver initialization failed!");
                throw new RuntimeException(e);
            }
        }
        return driver;
    }

    private static DesiredCapabilities getDesiredCapabilities() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:deviceName", config.getProperty("device.name"));
        capabilities.setCapability("appium:platformName", config.getProperty("platform.name"));
        capabilities.setCapability("appium:appPackage", config.getProperty("app.package"));
        capabilities.setCapability("appium:appActivity", config.getProperty("app.activity"));
        capabilities.setCapability("appium:automationName", config.getProperty("automation.name"));
        capabilities.setCapability("appium:newCommandTimeout", config.getProperty("new.command.timeout"));
        return capabilities;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
