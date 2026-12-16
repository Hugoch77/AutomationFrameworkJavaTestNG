package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage{

    private static final By USER = By.id("user-name");
    private static final By PASS = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    @Step("Enter username: {username}")
    public LoginPage enterUser(String username){
        write(USER, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password){
        write(PASS, password);
        return this;
    }

    @Step("Click on Login button")
    public InventoryPage clickLogin(){
        click(LOGIN_BUTTON);
        return new InventoryPage();
    }

    @Step("Click on Login button expecting error message")
    public LoginPage clickLoginExpectingError(){
        click(LOGIN_BUTTON);
        return this;
    }

    @Step("Get the error message")
    public String getErrorMessage(){
        return getText(ERROR_MESSAGE);
    }
}
