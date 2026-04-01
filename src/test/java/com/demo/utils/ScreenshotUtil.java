package com.demo.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.*;

public class ScreenshotUtil {

    private ScreenshotUtil() {}

    public static byte[] captureScreenshotAsBytes(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static String saveScreenshotFile(WebDriver driver, String scenarioName) {
        try {
            byte[] screenshot = captureScreenshotAsBytes(driver);

            Path screenshotDir = Paths.get("screenshots");
            Files.createDirectories(screenshotDir);

            String safeName = scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_");
            Path destination = screenshotDir.resolve(safeName + ".png");

            Files.write(destination, screenshot);

            return destination.toAbsolutePath().toString();
        } catch (Exception e) {
            throw new RuntimeException("Unable to save screenshot: " + e.getMessage());
        }
    }
}