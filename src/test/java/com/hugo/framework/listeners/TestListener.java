package com.hugo.framework.listeners;

import com.hugo.framework.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ScreenshotUtils.takeScreenshot(result.getMethod().getMethodName());
    }
}
