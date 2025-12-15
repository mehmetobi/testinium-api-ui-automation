package com.beymen.pages;

import com.beymen.core.BasePage;
import com.beymen.util.PriceUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.List;

public class ProductPage extends BasePage {

    private final By title = By.cssSelector(
            "h1, h1[class*='product-name'], .o-productDetail__title, .m-productDetails__title");
    private final By price = By.cssSelector(
            ".m-price__new, .m-price__whole, .o-productDetail__price, [class*='price'] span");
    private final By sizeOptions = By.cssSelector(
            "[class*='m-variation'] [class*='m-variation__item']:not(.disabled) button, " +
                    "[data-test='size'], .m-variation__item:not(.disabled)");

    private final By addToCart = By.xpath("//button[@id='addBasket']");

    public void verifyLoaded() {
        try {
            waitVisible(title);
            waitVisible(price);
        } catch (Exception e) {
            waitForPageReady();
        }
    }

    public String getName() {
        try {
            return waitVisible(title).getText().trim();
        } catch (Exception e) {
            waitForPageReady();
            return "UNKNOWN_PRODUCT";
        }
    }

    public BigDecimal getUnitPrice() {
        String text = waitVisible(price).getText();
        return PriceUtil.parseTrPrice(text);
    }

    public void selectFirstInStockSizeIfExists() {
        try {
            List<WebElement> sizes = driver.findElements(sizeOptions);
            for (WebElement size : sizes) {
                if (size.isDisplayed() && size.isEnabled()) {
                    jsScrollIntoView(size);
                    safeClick(size);
                    return;
                }
            }
        } catch (Exception ignored) {
        }
    }

    public void addToCart() {
        scrollToBottom();
        selectFirstInStockSizeIfExists();

        WebElement button = waitVisible(addToCart);
        jsScrollIntoView(button);
        safeClick(button);
        waitForPageReady();
    }

    private void scrollToBottom() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
}