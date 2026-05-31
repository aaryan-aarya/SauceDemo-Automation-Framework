package com.saucedemo.automation.tests;

import com.saucedemo.automation.base.BaseTest;
import com.saucedemo.automation.pages.LoginPage;
import com.saucedemo.automation.utils.ExcelUtil;
import org.testng.annotations.Listeners;
import com.saucedemo.automation.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
@Listeners(TestListener.class)

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return ExcelUtil.getLoginData();
    }

    @Test(dataProvider = "loginData")
    public void validLoginTest(
            String username,
            String password) {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                username,
                password);

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("inventory"));
    }

    @Test
    public void invalidLoginTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "locked_out_user",
                "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage()
                        .contains("locked out"));
    }
}