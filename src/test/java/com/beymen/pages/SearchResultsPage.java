package com.beymen.pages;

import com.beymen.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Random;

public class SearchResultsPage extends BasePage {

    // Not: Sayfada instability olduğu için ilk sıradaki 3 ürünün locator ı nı not aldım.
    private final By productCards = By.xpath(
            "/html/body/header/div[2]/div[2]/div/div/div/div[2]/div/div/div/div[1]/div/a/div/img | " +
                    "/html/body/header/div[2]/div[2]/div/div/div/div[2]/div/a/div/img | " +
                    "/html/body/header/div[2]/div[2]/div/div/div/div[3]/div/a/div/img"
    );

    public void verifyLoaded() {
    //En az bir ürün görünene bekliyoruz.
        waitAllVisible(productCards);
    }

    public void selectRandomProduct() {
        List<WebElement> items = waitAllVisible(productCards);
        items.removeIf(el -> !el.isDisplayed());

        if (items.isEmpty()) {
            throw new IllegalStateException("Listelenecek ürün bulunamadı");
        }

        WebElement product = items.get(new Random().nextInt(items.size()));

        jsScrollIntoView(product);
        safeClick(product);
        waitForPageReady();
    }
}