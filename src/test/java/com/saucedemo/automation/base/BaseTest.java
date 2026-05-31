package com.saucedemo.automation.base;

import com.saucedemo.automation.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Listeners;
import com.saucedemo.automation.listeners.TestListener;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver =
                DriverFactory.getDriver();

        driver.get(
                "https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}