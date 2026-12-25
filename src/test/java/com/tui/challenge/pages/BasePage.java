package com.tui.challenge.pages;

import com.tui.challenge.config.Config;
import com.tui.challenge.driver.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    private final WebDriverWait wait = new WebDriverWait(
            DriverManager.get(),
            Duration.ofSeconds(Long.parseLong(Config.get("wait.seconds"))));

    protected static By resourceId(String id) {
        return AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"" + id + "\")");
    }

    private WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitFor(By locator) {
        visible(locator);
    }

    protected void tap(By locator) {
        visible(locator).click();
    }

    protected void type(By locator, String text) {
        visible(locator).sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText();
    }

    protected void waitForAttribute(By locator, String name, String value) {
        wait.until(driver -> value.equals(driver.findElement(locator).getAttribute(name)));
    }

    protected boolean isPresent(By locator) {
        return !DriverManager.get().findElements(locator).isEmpty();
    }
}
