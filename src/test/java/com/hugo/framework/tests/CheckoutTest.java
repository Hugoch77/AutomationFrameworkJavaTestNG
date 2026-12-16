package com.hugo.framework.tests;

import com.hugo.framework.base.BaseTest;
import com.hugo.framework.data.CheckoutData;
import com.hugo.framework.pages.CartPage;
import com.hugo.framework.pages.LoginPage;
import com.hugo.framework.utils.JsonReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.List;

public class CheckoutTest extends BaseTest {

    private static final String USER = "standard_user";
    private static final String PASS = "secret_sauce";
    private static final String PRODUCT = "Sauce Labs Backpack";

    @DataProvider(name = "checkoutData", parallel = true)
    public Object[][] checkoutData() {
        List<CheckoutData> buyers = JsonReader.readList("testdata/checkout-data.json", CheckoutData.class);
        Object[][] data = new Object[buyers.size()][1];
        for (int i = 0; i < buyers.size(); i++) {
            data[i][0] = buyers.get(i);
        }
        return data;
    }

    @Test(dataProvider = "checkoutData", groups = {"smoke", "regression"})
    public void shouldCompleteCheckoutWithOneProduct(CheckoutData buyer) {
        CartPage cartPage = new LoginPage()
                .enterUser(USER)
                .enterPassword(PASS)
                .clickLogin()
                .addProductToCart(PRODUCT)
                .goToCart();
        Assert.assertEquals(cartPage.getProductNames(), List.of(PRODUCT), "Cart should contain only the added product");

        String confirmationMessage = cartPage
                .checkout()
                .fillInformation(buyer.firstName(), buyer.lastName(), buyer.postalCode())
                .continueToOverview()
                .finish()
                .getConfirmationMessage();
        Assert.assertEquals(confirmationMessage, "Thank you for your order!", "Order should be confirmed");
    }
}
