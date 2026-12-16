package com.hugo.framework.listeners;

import com.hugo.framework.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger LOG = LogManager.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRIES = Integer.parseInt(ConfigReader.get("retry.count"));

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result){
        if (attempts < MAX_RETRIES){
            attempts++;
            LOG.warn("Retrying {} (attempt {} of {})", result.getMethod().getMethodName(), attempts, MAX_RETRIES);
            return true;
        }
        return false;
    }
}
