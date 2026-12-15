package com.hugo.framework.base;

import com.hugo.framework.config.ConfigReader;
import com.hugo.framework.driver.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    protected void initDriverAndUrl(){
        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    protected void tearDown(){
        DriverFactory.quitDriver();
    }
}
