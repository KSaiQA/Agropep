package com.testing.pepsico.reporting;

import com.testing.pepsico.context.TestContext;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShot {

    private static int number = 1;

    public static String capture(String scenarioName) {
        WebDriver driver = TestContext.get().getDriver();
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
        String dest = "Report/web/" + ExtentReportManager.RUN + "/screenshots/" + scenarioName + ".png";
        File destination = new File(dest);
        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        number++;
        return dest;
    }
}