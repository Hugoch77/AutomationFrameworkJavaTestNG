package com.hugo.framework.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage{

    private static final By USER = By.id("user-name");
    private static final By PASS = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

    public LoginPage enterUser(String username){
        write(USER, username);
        return this;
    }

    public LoginPage enterPassword(String password){
        write(PASS, password);
        return this;
    }

    public InventoryPage clickLogin(){
        click(LOGIN_BUTTON);
        return new InventoryPage();
    }

    public LoginPage clickLoginExpectingError(){
        click(LOGIN_BUTTON);
        return this;
    }

    public String getErrorMessage(){
        return getText(ERROR_MESSAGE);
    }
}
