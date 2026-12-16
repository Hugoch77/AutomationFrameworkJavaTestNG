package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InventoryPage extends BasePage{

    private static final By TITLE = By.cssSelector("[data-test='title']");

    @Step("Get the title of the page")
    public String getTitle(){
        return getText(TITLE);
    }
}
