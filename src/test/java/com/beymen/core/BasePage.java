package com.beymen.core;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

/**
 * Main methods
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final FluentWait<WebDriver> wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementClickInterceptedException.class);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> waitAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected void click(By locator) {
        WebElement el = waitClickable(locator);
        safeClick(el);
    }

    protected void safeClick(WebElement el) {
        wait.until(driver1 -> {
            try {
                el.click();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    protected void type(By locator, CharSequence text, boolean clear) {
        WebElement el = waitVisible(locator);
        if (clear) {
            el.clear();
        }
        el.sendKeys(text);
    }

    protected void pressEnter(By locator) {
        waitVisible(locator).sendKeys(Keys.ENTER);
    }

    protected <T> T until(Function<WebDriver, T> condition) {
        return wait.until(condition);
    }

    protected void jsScrollIntoView(WebElement el) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
    }

    protected boolean isPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected void waitForPageReady() {
        ExpectedCondition<Boolean> jsLoad = wd ->
                ((JavascriptExecutor) wd)
                        .executeScript("return document.readyState")
                        .toString().equals("complete");
        wait.until(jsLoad);
    }
}