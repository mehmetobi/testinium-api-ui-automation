package com.beymen.pages;

import com.beymen.core.BasePage;
import com.beymen.util.PriceUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.math.BigDecimal;

public class CartPage extends BasePage {

    private final By goToCart = By.cssSelector(
            "a[href*='cart'], a[href*='sepet'], a[class*='go-to-basket'], a[class*='m-notification__button']");
    private final By cartTitle = By.cssSelector(
            "h1, h2, .m-basket__title, [class*='basket'] [class*='title']");

    private final By qtySelect = By.id("quantitySelect0-key-0");

    private final By lineUnitPrice = By.cssSelector("span.m-orderSummary__value");
    private final By lineTotal = By.xpath("/html/body/div[2]/div[1]/div/div/div[2]/div[1]/div[2]/ul/li[1]/span[2]");

    private final By removeBtn = By.cssSelector(
            "button[class*='remove'], a[class*='remove'], .m-basket__remove");

    private final By emptyMessage = By.cssSelector(
            "[class*='empty'], .m-basket__noProduct, [data-test='empty-cart']");

    public void openCartOverlayIfNeeded() {
        try {
            WebElement go = driver.findElement(goToCart);
            if (go.isDisplayed()) {
                jsScrollIntoView(go);
                safeClick(go);
            }
        } catch (Exception ignored) {
        }
        waitVisible(cartTitle);
    }

    public BigDecimal getUnitPrice() {
        String text = waitVisible(lineUnitPrice).getText();
        return PriceUtil.parseTrPrice(text);
    }

    public void setQuantityTo2() {
        try {
            WebElement selectElement = waitVisible(qtySelect);
            jsScrollIntoView(selectElement);

            Select select = new Select(selectElement);
            select.selectByValue("2");

            waitForPageReady();
        } catch (Exception ignored) {
        }
    }

    public int getQuantity() {
        try {
            WebElement selectElement = driver.findElement(qtySelect);
            Select select = new Select(selectElement);
            String value = select.getFirstSelectedOption().getAttribute("value");
            return Integer.parseInt(value);
        } catch (Exception e) {
            return 1;
        }
    }

    public BigDecimal getLineTotal() {
        String text = waitVisible(lineTotal).getText();
        return PriceUtil.parseTrPrice(text);
    }

    public void removeItem() {
        click(removeBtn);
        waitForPageReady();
    }

    public boolean isEmpty() {
        return isPresent(emptyMessage) && driver.findElement(emptyMessage).isDisplayed();
    }
}