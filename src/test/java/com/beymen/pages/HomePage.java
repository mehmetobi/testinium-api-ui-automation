package com.beymen.pages;

import com.beymen.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    private final By searchInput = By.xpath("//input[@placeholder='Ürün, Marka Arayın']");
    private final By cookieBtn = By.id("onetrust-accept-btn-handler");

    private final By genderManButton = By.id("genderManButton");
    private final By genderWomanButton = By.id("genderWomanButton");

    private final By deleteSearchButton = By.xpath("//button[normalize-space()='Sil']");

    public void open() {
        driver.get("https://www.beymen.com/");
        waitForPageReady();
    }

    public void acceptCookies() {
        try {
            if (isPresent(cookieBtn)) {
                WebElement btn = driver.findElement(cookieBtn);
                if (btn.isDisplayed()) {
                    jsScrollIntoView(btn);
                    safeClick(btn);
                }
            }
        } catch (Exception ignored) {
        }
    }

    private By resolveSearchBox() {
        return searchInput;
    }

    public void typeSearch(String text) {
        By box = resolveSearchBox();
        type(box, text, true);
    }

    public void clearSearch() {
        click(deleteSearchButton);
    }

    public void submitSearch() {
        pressEnter(resolveSearchBox());
    }

    public void verifyLoaded() {
        waitVisible(resolveSearchBox());
    }

    public void selectGender(String gender) {
        if ("Erkek".equals(gender)) {
            click(genderManButton);
        } else {
            click(genderWomanButton);
        }
    }
}