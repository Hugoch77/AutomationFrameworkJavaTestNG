package com.hugo.framework.driver;

import com.hugo.framework.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

public final class DriverFactory {

    private static final Logger LOG = LogManager.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory(){
        // Utility class: Must not be instantiated
    }

    private static WebDriver createRemoteDriver(Capabilities options) {
        String gridUrl = ConfigReader.get("grid.url");
        try {
            return new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid grid.url: " + gridUrl, e);
        }
    }

    public static void initDriver(){
        BrowserType browser = BrowserType.fromString(ConfigReader.get("browser"));
        boolean isHeadless = Boolean.parseBoolean(ConfigReader.get("headless"));
        boolean isRemote = Boolean.parseBoolean(ConfigReader.get("remote"));
        WebDriver driver = switch (browser){
            case CHROME -> {
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false,
                        "profile.password_manager_leak_detection", false));
                if(isHeadless){
                    options.addArguments("--headless=new");
                }
                yield isRemote ? createRemoteDriver(options) : new ChromeDriver(options);
            }
            case EDGE -> {
                EdgeOptions options = new EdgeOptions();
                if(isHeadless){
                    options.addArguments("--headless=new");
                }
                yield isRemote ? createRemoteDriver(options) : new EdgeDriver(options);
            }
            case FIREFOX -> {
                FirefoxOptions options = new FirefoxOptions();
                if(isHeadless){
                    options.addArguments("-headless");
                }
                yield isRemote ? createRemoteDriver(options) : new FirefoxDriver(options);
            }
        };
        DRIVER.set(driver);
        LOG.info("Browser started: {} (headless={}, remote={})", browser, isHeadless, isRemote);
    }

    public static WebDriver getDriver(){
        WebDriver driver = DRIVER.get();
        if(driver == null){
            throw new IllegalStateException("Driver not initialized. Call initDriver() first");
        }
        return driver;
    }

    public static void quitDriver(){
        WebDriver driver = DRIVER.get();
        if(driver != null){
            LOG.info("Closing browser");
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }

}
