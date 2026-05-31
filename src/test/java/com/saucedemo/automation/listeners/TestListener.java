package com.saucedemo.automation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.saucedemo.automation.base.BaseTest;
import com.saucedemo.automation.utils.ExtentManager;
import com.saucedemo.automation.utils.ScreenshotUtil;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;
import com.saucedemo.automation.listeners.TestListener;

public class TestListener implements ITestListener {

    private static final ExtentReports extent =
            ExtentManager.getInstance();

    private ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        System.out.println(
                "LISTENER STARTED : "
                        + result.getMethod()
                        .getMethodName());

        test =
                extent.createTest(
                        result.getMethod()
                                .getMethodName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        BaseTest base =
                (BaseTest) result.getInstance();

        String screenshot =
                ScreenshotUtil.captureScreenshot(
                        base.driver,
                        result.getMethod()
                                .getMethodName()
                                + "_PASS");

        test.pass("Test Passed");

        try {

            if (screenshot != null) {

                test.addScreenCaptureFromPath(
                        screenshot);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        BaseTest base =
                (BaseTest) result.getInstance();

        String screenshot =
                ScreenshotUtil.captureScreenshot(
                        base.driver,
                        result.getMethod()
                                .getMethodName()
                                + "_FAIL");

        test.fail(result.getThrowable());

        try {

            if (screenshot != null) {

                test.addScreenCaptureFromPath(
                        screenshot);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        System.out.println(
                "EXTENT REPORT FLUSHED");

        extent.flush();
    }
}