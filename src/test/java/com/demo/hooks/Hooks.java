package com.demo.hooks;

import com.demo.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.NoSuchWindowException;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {

        try {
            if (scenario.isFailed()) {

                // ✅ Make sure driver is alive before taking screenshot
                try {
                    driver.getTitle(); // this throws exception if browser is closed
                } catch (NoSuchWindowException e) {
                    System.out.println("Browser is already closed, cannot capture screenshot.");
                    return;
                }

                // ✅ Capture & attach screenshot
                byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes(driver);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");

                // ✅ Save screenshot file
                ScreenshotUtil.saveScreenshotFile(driver, scenario.getName());
            }
        }
        finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}