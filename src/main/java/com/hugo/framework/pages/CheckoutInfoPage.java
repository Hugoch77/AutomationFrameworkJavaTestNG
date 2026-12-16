package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutInfoPage extends BasePage{

    private static final By FIRST_NAME = By.cssSelector("[data-test='firstName']");
    private static final By LAST_NAME = By.cssSelector("[data-test='lastName']");
    private static final By POSTAL_CODE = By.cssSelector("[data-test='postalCode']");
    private static final By CONTINUE_BUTTON = By.cssSelector("[data-test='continue']");

    @Step("Fill buyer information: {firstName} {lastName}, {postalCode}")
    public CheckoutInfoPage fillInformation(String firstName, String lastName, String postalCode) {
        write(FIRST_NAME, firstName);
        write(LAST_NAME, lastName);
        write(POSTAL_CODE, postalCode);
        return this;
    }

    @Step("Click on Continue button")
    public CheckoutOverviewPage continueToOverview() {
        click(CONTINUE_BUTTON);
        return new CheckoutOverviewPage();
    }
}
