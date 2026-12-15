package com.hugo.framework.pages;

import org.openqa.selenium.By;

public class InventoryPage extends BasePage{

    private static final By TITLE = By.cssSelector("[data-test='title']");

    public String getTitle(){
        return getText(TITLE);
    }
}
