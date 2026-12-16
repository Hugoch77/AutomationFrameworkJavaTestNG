package com.hugo.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InventoryPage extends BasePage{

    private static final By TITLE = By.cssSelector("[data-test='title']");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");

    private By addToCartButton(String productName) {
        // Finds the product card by its visible name, then its "Add to cart" button
        return By.xpath("//div[@data-test='inventory-item-name' and text()='" + productName + "']"
                + "/ancestor::div[@data-test='inventory-item']//button");
    }

    @Step("Get the title of the page")
    public String getTitle(){
        return getText(TITLE);
    }

    @Step("Add product to cart: {productName}")
    public InventoryPage addProductToCart(String productName) {
        click(addToCartButton(productName));
        return this;
    }

    @Step("Go to the cart")
    public CartPage goToCart() {
        click(CART_LINK);
        return new CartPage();
    }
}
