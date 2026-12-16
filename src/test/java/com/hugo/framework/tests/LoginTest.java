package com.hugo.framework.tests;

import com.hugo.framework.base.BaseTest;
import com.hugo.framework.data.LoginData;
import com.hugo.framework.pages.InventoryPage;
import com.hugo.framework.pages.LoginPage;
import com.hugo.framework.utils.JsonReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.List;

public class LoginTest extends BaseTest {

    private static final String USER = "standard_user";
    private static final String PASS = "secret_sauce";

    @DataProvider(name = "invalidLoginData", parallel = true)
    public Object[][] invalidLoginData() {
        List<LoginData> cases = JsonReader.readList("testdata/invalid-login.json", LoginData.class);
        Object[][] data = new Object[cases.size()][1];
        for (int i = 0; i < cases.size(); i++) {
            data[i][0] = cases.get(i);
        }
        return data;
    }

    @Test(groups = {"smoke", "regression"})
    public void shouldLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage();
        InventoryPage inventoryPage = loginPage
                .enterUser(USER)
                .enterPassword(PASS)
                .clickLogin();
        Assert.assertEquals(inventoryPage.getTitle(), "Products", "Correct username and password should get you to inventory page");
    }

    @Test(dataProvider = "invalidLoginData", groups = {"regression"})
    public void shouldShowErrorForInvalidCredentials(LoginData loginData) {
        LoginPage loginPage = new LoginPage();
        String errorMessage = loginPage
                .enterUser(loginData.username())
                .enterPassword(loginData.password())
                .clickLoginExpectingError()
                .getErrorMessage();
        Assert.assertEquals(errorMessage, loginData.expectedError(), "Username: '" + loginData.username() + "' would define the type of error");
    }
}
