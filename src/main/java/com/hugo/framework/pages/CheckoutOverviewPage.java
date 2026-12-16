package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutOverviewPage extends BasePage{

    private static final By FINISH_BUTTON = By.cssSelector("[data-test='finish']");

    @Step("Click on Finish button")
    public CheckoutCompletePage finish() {
        click(FINISH_BUTTON);
        return new CheckoutCompletePage();
    }
}
