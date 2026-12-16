package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage{

    private static final By CONFIRMATION_HEADER = By.cssSelector("[data-test='complete-header']");

    @Step("Get the confirmation message")
    public String getConfirmationMessage() {
        return getText(CONFIRMATION_HEADER);
    }
}
