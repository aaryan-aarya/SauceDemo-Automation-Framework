package com.saucedemo.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        try {

            File folder =
                    new File("screenshots");

            if (!folder.exists()) {

                folder.mkdirs();
            }

            String fileName =
                    testName + "_"
                            + System.currentTimeMillis()
                            + ".png";

            String path =
                    "screenshots/"
                            + fileName;

            File source =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE);

            File destination =
                    new File(path);

            FileUtils.copyFile(
                    source,
                    destination);

            System.out.println(
                    "Screenshot Saved : "
                            + destination.getAbsolutePath());

            return destination.getAbsolutePath();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}