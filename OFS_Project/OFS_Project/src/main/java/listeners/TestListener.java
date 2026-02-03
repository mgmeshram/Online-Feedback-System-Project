package listeners;

import org.testng.*;
import com.aventstack.extentreports.*;
import org.openqa.selenium.WebDriver;
import utilities.*;

public class TestListener implements ITestListener {

    ExtentReports report = ExtentReportManager.getReport();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = report.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
        
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // 1. Log the failure exception
        test.fail(result.getThrowable());

        try {
            // 2. Access the STATIC driver directly from BaseTest
            // This replaces the complex reflection code
            WebDriver driver = base.BaseTest.driver; 

            // 3. Call your capture method: ScreenshotUtil.capture(driver, name)
            String screenshotPath = ScreenshotUtil.capture(driver, result.getName());

            // 4. Attach the captured file to the Extent Report
            test.addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            test.info("Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        report.flush();
    }
}