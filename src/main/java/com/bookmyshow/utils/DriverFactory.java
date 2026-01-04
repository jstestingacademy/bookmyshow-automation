package com.bookmyshow.utils;



import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver initDriver() {

        String execution = ConfigReader.get("execution");
        String browser = ConfigReader.get("browser");

        try {
            if ("grid".equalsIgnoreCase(execution)) {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");

                driver.set(new RemoteWebDriver(
                        new URL(ConfigReader.get("grid.url")), options));
            } else {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                driver.set(new ChromeDriver(options));
            }
        } catch (Exception e) {
            throw new RuntimeException("Driver initialization failed", e);
        }

        driver.get().manage().window().maximize();
        return driver.get();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
