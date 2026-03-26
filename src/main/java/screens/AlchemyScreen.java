package screens;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import locators.AlchemyLocators;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AlchemyScreen {

    protected AppiumDriver driver;

    @AndroidFindBy(xpath = AlchemyLocators.PLAY_BUTTON_XPATH)
    private WebElement playButton;

    @AndroidFindBy(xpath = AlchemyLocators.HINTS_BUTTON_XPATH)
    private WebElement hintsButton;

    @AndroidFindBy(xpath = AlchemyLocators.WATCH_ADS_BUTTON_XPATH)
    private WebElement watchAdsButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='4']")
    private WebElement quantityOfHints;

    public AlchemyScreen(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public AlchemyScreen tapPlayButton() {
        waitUntilElementIsVisible(playButton);
        playButton.click();
        return new AlchemyScreen(driver);
    }

    public AlchemyScreen tapHintsButton() {
        waitUntilElementIsVisible(hintsButton);
        hintsButton.click();
        return new AlchemyScreen(driver);
    }

    public Double getQuantityOfHints() {
        waitUntilElementIsVisible(quantityOfHints);
        return Double.parseDouble(quantityOfHints.getAttribute("text"));
    }

    public AlchemyScreen tapWatchAdsButton() {
        waitUntilElementIsVisible(watchAdsButton);
        watchAdsButton.click();
        return new AlchemyScreen(driver);
    }

    private void waitUntilElementIsVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
