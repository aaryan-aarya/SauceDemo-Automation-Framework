package com.saucedemo.automation.tests;

import com.saucedemo.automation.base.BaseTest;
import com.saucedemo.automation.pages.InventoryPage;
import com.saucedemo.automation.pages.LoginPage;
import org.testng.annotations.Listeners;
import com.saucedemo.automation.listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.Test;
@Listeners(TestListener.class)

public class ProductTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        InventoryPage inventoryPage =
                new InventoryPage(driver);

        inventoryPage.addBackpackToCart();

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Remove"),
                "Product was not added to cart");
    }
}