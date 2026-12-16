package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import java.util.List;

public class CartPage extends BasePage{

    // Scoped to the cart list: the inventory page uses the same data-test for its product names
    private static final By PRODUCT_NAMES = By.cssSelector("[data-test='cart-list'] [data-test='inventory-item-name']");
    private static final By CHECKOUT_BUTTON = By.cssSelector("[data-test='checkout']");

    @Step("Get the product names in the cart")
    public List<String> getProductNames() {
        return getTexts(PRODUCT_NAMES);
    }

    @Step("Click on Checkout button")
    public CheckoutInfoPage checkout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutInfoPage();
    }
}
