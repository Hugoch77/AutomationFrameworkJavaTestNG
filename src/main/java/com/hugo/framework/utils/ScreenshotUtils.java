package com.hugo.framework.utils;

import com.hugo.framework.config.ConfigReader;
import com.hugo.framework.driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {

    private static final Logger LOG = LogManager.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() {
        // Utility class: must not be instantiated
    }

    public static byte[] takeScreenshot(String testName){
        byte[] image = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
        String fileName = testName + "_" + LocalDateTime.now().format(TIMESTAMP) + ".png";
        Path file = Path.of(ConfigReader.get("screenshots.dir"), fileName);
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, image);
            LOG.info("Screenshot saved: {}", file);
        } catch (IOException e){
            throw new IllegalStateException("Could not save the screenshot " + file, e);
        }
        return image;
    }
}
