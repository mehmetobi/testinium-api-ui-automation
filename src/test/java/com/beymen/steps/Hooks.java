package com.beymen.steps;

import com.beymen.core.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    @Before
    public void beforeScenario(Scenario sc) {
        System.out.println("[HOOK] Starting scenario: " + sc.getName());
        DriverFactory.getDriver();
    }

    @After
    public void afterScenario(Scenario sc) {
        System.out.println("[HOOK] Finished scenario: " + sc.getName() + " - status=" + sc.getStatus());
        try {
            if (sc.isFailed()) {
                byte[] ss = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
                sc.attach(ss, "image/png", "failure.png");
            }
        } catch (Exception ignored) {}
        DriverFactory.quitDriver();
    }


    private void saveToDisk(byte[] png) {
        try {
            File dir = new File("target/logs/screenshots");
            if (!dir.exists()) dir.mkdirs();
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Files.write(new File(dir, "fail_" + ts + ".png").toPath(), png);
        } catch (Exception ignored) {}
    }
}
