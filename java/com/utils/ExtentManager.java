package com.utils;
 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
 
public class ExtentManager {
 
    private static ExtentReports extent;
    private static ExtentTest test;
 
    public static ExtentReports getExtentReports() {
        if (extent == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String reportPath = System.getProperty("user.dir") + "/target/Reports/TestReport_" + timestamp + ".html";
 
            ExtentSparkReporter sparkReport = new ExtentSparkReporter(reportPath);
            sparkReport.config().setTheme(Theme.DARK);
            sparkReport.config().setDocumentTitle("BestBuy Report");
            sparkReport.config().setReportName("ProfilePage Functional Testing");
            sparkReport.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
 
            extent = new ExtentReports();
            extent.attachReporter(sparkReport);
 
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Tester", "Sreeranjana");
        }
        return extent;
    }
 
    public static ExtentTest getTest() {
        return test;
    }
 
    public static void setTest(ExtentTest extentTest) {
        test = extentTest;
    }
}