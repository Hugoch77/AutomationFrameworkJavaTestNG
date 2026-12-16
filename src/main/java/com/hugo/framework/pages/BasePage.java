package com.hugo.framework.pages;

import com.hugo.framework.config.ConfigReader;
import com.hugo.framework.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        int timeoutSeconds = Integer.parseInt(ConfigReader.get("explicit.wait.seconds"));
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(timeoutSeconds));
    }

    protected void click(By locator) {
        log.info("Click on {}", locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void write(By locator, String text) {
        log.info("Typing into {}", locator);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        log.info("Getting the text from {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected List<String> getTexts(By locator) {
        log.info("Getting the texts from {}", locator);
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    protected boolean isDisplayed(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitForUrlContaining(String partialUrl) {
        wait.until(ExpectedConditions.urlContains(partialUrl));
    }
}
