package com.saucedemo.automation.tests;

import com.saucedemo.automation.base.BaseTest;
import com.saucedemo.automation.pages.*;
import org.testng.annotations.Listeners;
import com.saucedemo.automation.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;
@Listeners(TestListener.class)

public class CartTest extends BaseTest {

    @Test
    public void cartFlowTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        InventoryPage inventoryPage =
                new InventoryPage(driver);

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("cart"),
                "Cart page was not opened");
    }
}