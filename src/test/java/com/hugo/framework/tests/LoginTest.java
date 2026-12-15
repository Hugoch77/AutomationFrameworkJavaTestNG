package com.hugo.framework.tests;

import com.hugo.framework.base.BaseTest;
import com.hugo.framework.pages.InventoryPage;
import com.hugo.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String USER = "standard_user";
    private static final String LOCKED_USER = "locked_out_user";
    private static final String PASS = "secret_sauce";
    private static final String INVALID_PASS = "wrong_password";

    @Test(groups = {"smoke", "regression"})
    public void shouldLoginWithValidCredentials(){
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage
                .enterUser(USER)
                .enterPassword(PASS)
                .clickLogin();
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Correct username and password should get you to inventory page");
    }

    @Test(groups = {"regression"})
    public void shouldShowErrorForLockedUser(){
        LoginPage loginPage = new LoginPage();
        String errorMessage = loginPage
                .enterUser(LOCKED_USER)
                .enterPassword(PASS)
                .clickLoginExpectingError()
                .getErrorMessage();
        Assert.assertEquals(errorMessage, "Epic sadface: Sorry, this user has been locked out.", "Locked user should see the lockout error");
    }

    @Test(groups = {"regression"})
    public void shouldShowErrorForWrongPassword(){
        LoginPage loginPage = new LoginPage();
        String errorMessage = loginPage
                .enterUser(USER)
                .enterPassword(INVALID_PASS)
                .clickLoginExpectingError()
                .getErrorMessage();
        Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service", "Wrong username or password " +
                "should see the not match error");
    }
}
