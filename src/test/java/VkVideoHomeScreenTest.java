import io.appium.java_client.AppiumDriver;
import locators.VkVideoHomeLocators;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import screens.VkVideoHomeScreen;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
public class VkVideoHomeScreenTest {

    // todo должен обнуляться
    protected AppiumDriver driver;

    @BeforeEach
    @SneakyThrows
    public void setUp() {
        log.info("Driver: initializing before test\n");
        driver = Initializer.getDriver(getDesiredCapabilities());
        Thread.sleep(2000);
        log.info("!!! Starting test !!!\n");
    }

    @AfterEach
    public void teatDown() {
        log.info("Driver: closing after test\n");
        Initializer.quitDriver();
    }

    @Test
    @DisplayName("Click on the first video")
    public void tapOTheFirstVideoTest() {
        VkVideoHomeScreen vkVideoHomeScreen = new VkVideoHomeScreen(driver);
        vkVideoHomeScreen.tapOnTheFirstVideo();
        assertTrue(checkProgressBar());
    }

    @SneakyThrows
    private boolean checkProgressBar() {
        // кликаем на воспроизводящееся видео, чтобы прогресс-бар появился
        tapByCoordinate(510, 266);
        WebElement progressBar = driver.findElement(
                By.xpath(VkVideoHomeLocators.VIDEO_PROGRESS_BAR_XPATH)
        );
        double progressInSeconds = Double.parseDouble(progressBar.getAttribute("text"));
        return progressInSeconds > 0;
    }

    private void tapByCoordinate(int x, int y) {
        PointerInput touch = new PointerInput(PointerInput.Kind.TOUCH, "touch");
        Sequence tap = new Sequence(touch, 1);

        tap.addAction(touch.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
        tap.addAction(touch.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(touch.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(tap));
    }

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
        capabilities.setCapability("appium:appPackage", config.getProperty("vk.app.package"));
        capabilities.setCapability("appium:appActivity", config.getProperty("vk.app.activity"));
        capabilities.setCapability("appium:automationName", config.getProperty("automation.name"));
        capabilities.setCapability("appium:newCommandTimeout", config.getProperty("new.command.timeout"));
        return capabilities;
    }
}
