package com.hugo.framework.listeners;

import com.hugo.framework.base.BaseTest;
import com.hugo.framework.utils.ScreenshotUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    private static final Logger LOG = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        LOG.info("START: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOG.info("PASS: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOG.error("FAIL: {}", testName, result.getThrowable());
        if (!(result.getInstance() instanceof BaseTest)) {
            return;
        }
        byte[] screenshot = ScreenshotUtils.takeScreenshot(testName);
        Allure.attachment("Screenshot on failure", "image/png", new ByteArrayInputStream(screenshot), AttachmentOptions.withFileExtension(".png"));
    }
}
