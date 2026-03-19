package com.driverSetup;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
 
import io.github.bonigarcia.wdm.WebDriverManager;
 
public class BaseStep {
    public static WebDriver driver;
    public static ChromeOptions options;
    public static EdgeOptions edgeoption;
    
 
public static WebDriver chromedriver() {
    WebDriverManager.chromedriver().setup();
    options = new ChromeOptions();
    options.addArguments("--start-maximized");
    options.addArguments("--inprivate");
    driver = new ChromeDriver(options);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://www.bestbuy.com/");
    return driver;
}
 
    public static WebDriver edgedriver() {
        edgeoption = new EdgeOptions();
        edgeoption.addArguments("--start-maximized");
        //edgeoption.addArguments("--inprivate");
        driver = new EdgeDriver(edgeoption);
        driver.get("https://www.bestbuy.com/");
        return driver;
    }
    public static void tearDown(){
        driver.close();
    }
}
 
 
 
