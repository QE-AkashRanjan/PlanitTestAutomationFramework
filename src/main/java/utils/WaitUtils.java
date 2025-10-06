package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class WaitUtils {
    private WebDriver driver;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForElementVisible(WebElement element, int timeoutSec) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitABit(int timeInSec){
        try {
            Thread.sleep(timeInSec* 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}