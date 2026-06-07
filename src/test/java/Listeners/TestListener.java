package Listeners;

import BaseTest.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed: " + result.getName());
        
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            WebDriver driver = ((BaseTest) testClass).getDriver();

            if (driver instanceof TakesScreenshot) {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                String timestamp = new SimpleDateFormat("yyyy_MM_dd__HH_mm_ss").format(new Date());
                String screenshotName = result.getName() + "_" + timestamp + ".png";
                Path destination = Paths.get("screenshots", screenshotName);

                try {
                    Files.createDirectories(destination.getParent()); // Create folder if it doesn't exist
                    Files.copy(screenshot.toPath(), destination);
                    System.out.println("Screenshot saved to: " + destination.toAbsolutePath());
                } catch (IOException e) {
                    System.err.println("Failed to save screenshot: " + e.getMessage());
                }
            } else {
                System.err.println("Driver does not support taking screenshots.");
            }
        } else {
             System.err.println("Could not get driver for screenshot. Test class is not an instance of BaseTest.");
        }
    }
}
