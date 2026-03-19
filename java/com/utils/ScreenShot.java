package com.utils;
 
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 
import io.github.bonigarcia.wdm.WebDriverManager;
 
public class ScreenShot {
 
	public static void captureScreen(WebDriver driver,String filename) throws IOException {
		
		TakesScreenshot screen = (TakesScreenshot)driver;  //instance
		File src=screen.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Screenshot/"+filename+".png");
		FileUtils.copyFile(src, dest);
	}
 
   public static String capture(WebDriver driver, String filename) throws IOException
	{
		String timestamp= new SimpleDateFormat("yyyy-mm-dd HH-mm-ss").format(new Date());
		String path= System.getProperty("user.dir")+"/target/Screenshots/" + filename + timestamp+ ".png";
		
		File source= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File(path));
		return path;
	}
 
}