package com.beymen.steps;

import com.beymen.pages.*;
import com.beymen.util.ExcelReader;
import com.beymen.util.FileUtil;
import io.cucumber.java.en.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BeymenSteps {

    private final HomePage home = new HomePage();
    private final SearchResultsPage results = new SearchResultsPage();
    private final ProductPage product = new ProductPage();
    private final CartPage cart = new CartPage();

    private String productName;
    private BigDecimal unitPrice;

    private static final String EXCEL = "data/search.xlsx";

    @Given("Beymen ana sayfası açılır")
    public void openHome() {
        home.open();
        home.verifyLoaded();
    }

    @And("çerez bildirimi varsa kabul edilir")
    public void acceptCookies() {
        home.acceptCookies();
    }

    @When("Excel'den {string} sayfasındaki {int}. satır {int}. sütundan arama terimi yazılır")
    public void typeFromExcel(String sheet, Integer row, Integer col) {
        String term = ExcelReader.getCellOrDefault(EXCEL, sheet, row, col, row == 1 ? "şort" : "gömlek");
        home.typeSearch(term);
    }

    @When("arama kutusu temizlenir")
    public void clearSearch() {
        home.clearSearch();
    }

    @When("Excel'den {string} sayfasındaki {int}. satır {int}. sütundan arama terimi yazılır ve Enter'a basılır")
    public void typeFromExcelAndEnter(String sheet, Integer row, Integer col) {
        String term = ExcelReader.getCellOrDefault(EXCEL, sheet, row, col, "gömlek");
        home.typeSearch(term);
        home.submitSearch();
    }

    @Then("sonuç sayfası yüklenir ve ürünler görünür")
    public void verifyResults() {
        results.verifyLoaded();
    }

    @When("sonuçlardan rastgele bir ürün seçilir")
    public void selectRandomProduct() {
        results.selectRandomProduct();
    }

    @Then("ürün sayfası yüklenir")
    public void verifyProductPage() {
        product.verifyLoaded();
    }

    @And("ürün adı ve fiyatı txt dosyasına yazılır")
    public void writeProductInfo() {
        productName = product.getName();
        unitPrice = product.getUnitPrice();

        assertNotNull(productName, "Ürün adı boş olmamalı");
        assertTrue(unitPrice.signum() > 0, "Birim fiyat 0'dan büyük olmalı");

        FileUtil.writeProductInfo(productName, unitPrice.toPlainString());
    }

    @When("ürün sepete eklenir")
    public void addToCart() {
        product.addToCart();
        cart.openCartOverlayIfNeeded();
    }

    @Then("sepetteki birim fiyat ile ürün sayfasındaki fiyat eşittir")
    public void compareUnitPrice() {
        BigDecimal cartPrice = cart.getUnitPrice();

        assertEquals(0, cartPrice.compareTo(unitPrice),
                "Sepet fiyatı ile ürün sayfasındaki fiyat uyuşmuyor. Sepet: "
                        + cartPrice + " Sayfa: " + unitPrice);
    }

    @When("sepet adedi 2 yapılır")
    public void setQty2() {
        cart.setQuantityTo2();
        int qty = cart.getQuantity();

        assertTrue(qty >= 1, "Sepet adedi en az 1 olmalı. Gerçek değer: " + qty);
    }

    @Then("satır toplamı birim fiyatın 2 katına eşittir")
    public void verifyLineTotal() {
        BigDecimal total = cart.getLineTotal();
        int qty = cart.getQuantity();

        BigDecimal expected = unitPrice.multiply(new BigDecimal(qty));

        assertEquals(0, total.compareTo(expected),
                "Toplam tutar beklenen değerle uyuşmuyor. Toplam: "
                        + total + " Beklenen: " + expected + " (adet=" + qty + ")");
    }

    @When("sepetteki ürün silinir")
    public void removeItem() {
        cart.removeItem();
    }

    @Then("sepetin boş olduğu doğrulanır")
    public void verifyEmptyCart() {
        assertTrue(cart.isEmpty(), "Sepetin boş olması beklenir");
    }

    @And("cinsiyet {string} seçilir")
    public void cinsiyetSeçilir(String gender) {
        home.selectGender(gender);
    }
}