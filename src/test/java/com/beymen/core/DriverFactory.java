package com.beymen.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> TL = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver getDriver() {
        WebDriver d = TL.get();
        if (d == null) {
            TL.set(createChrome());
            d = TL.get();
        }
        return d;
    }

    public static void quitDriver() {
        WebDriver d = TL.get();
        if (d != null) {
            d.quit();
            TL.remove();
        }
    }

    private static WebDriver createChrome() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions opt = new ChromeOptions();
        opt.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        opt.addArguments("--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
        opt.addArguments("--remote-allow-origins=*");

        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            opt.addArguments("--headless=new");
        }

        String chromeBin = System.getProperty("chrome.binary", "");
        if (!chromeBin.isBlank()) {
            opt.setBinary(chromeBin);
        }

        System.setProperty("webdriver.http.factory", "jdk-http-client");

        WebDriver drv = new ChromeDriver(opt);
        drv.manage().window().maximize();
        return drv;
    }
}