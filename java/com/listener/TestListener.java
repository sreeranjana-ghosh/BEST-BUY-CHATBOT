 package com.listener;
 
import com.aventstack.extentreports.Status;
import com.utils.ExtentManager;
import com.utils.ScreenShot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
 
public class TestListener implements ITestListener {
 
    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.setTest(
            ExtentManager.getExtentReports().createTest(result.getMethod().getMethodName())
        );
    }
    @Override
    public void onTestSuccess(ITestResult result) {
        logWithScreenshot(result, Status.PASS, "Test Passed ");
    }
 
    @Override
    public void onTestFailure(ITestResult result) {
        logWithScreenshot(result, Status.FAIL, "Test Failed : " + result.getThrowable().getMessage());
    }
 
    @Override
    public void onTestSkipped(ITestResult result) {
        logWithScreenshot(result, Status.SKIP, "Test Skipped : " + result.getThrowable().getMessage());
    }
 
    private void logWithScreenshot(ITestResult result, Status status, String message) {
        try {
            WebDriver driver = getDriverFromTest(result);
 
            if (driver != null) {
                String screenshotPath = ScreenShot.capture(driver, result.getMethod().getMethodName());
                ExtentManager.getTest().log(status, result.getMethod().getMethodName() + " - " + message);
                ExtentManager.getTest().addScreenCaptureFromPath(screenshotPath);
            } else {
                ExtentManager.getTest().log(status, result.getMethod().getMethodName() + " - " + message + " (No driver instance found)");
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 
    private WebDriver getDriverFromTest(ITestResult result) {
        try {
            java.lang.reflect.Field field = result.getTestClass()
                    .getRealClass()
                    .getDeclaredField("driver");
            field.setAccessible(true); // allow access even if private
            return (WebDriver) field.get(result.getInstance());
        } catch (Exception e) {
            return null;
        }
    }
    @Override
    public void onStart(ITestContext context) {
    	
    }
    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getExtentReports().flush();
    }
}
