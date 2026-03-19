package com.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogIn extends BasePage {

	public LogIn(WebDriver driver) {
		super(driver);
		
	}
	public void loadURL(String url) {
		driver.get(url);
	}
	public void clicklogin() {
		driver.findElement(By.className("tb-input")).click();
		
	}
	public void enteremail(String email) throws InterruptedException {
		//Thread.sleep(2000);
		WebElement email1 = driver.findElement(By.className("tb-input"));
		Thread.sleep(Duration.ofMinutes(2));
		//email1.sendKeys(email);
		//Thread.sleep(20000);
	}
//	public void continueButton() {
//		driver.findElement(By.xpath("/html/body/div[1]/div/section/main/div[2]/div/div/div[1]/div/div/div/div/div/form/div[2]/button")).click();
//	}
//
//
//
//	
//	public String getErrorMessage() {
//		WebElement invalidMobileNumber = driver.findElement(By.className("login-signup-form__phone-number-error"));
//		return invalidMobileNumber.getText();
// 
//	}
//
//public void RadioButton() {
//	try {
//		Thread.sleep(20000);
//	} catch (InterruptedException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	WebElement radiopass = driver.findElement(By.xpath("//label[@for='email-code-radio']"));
//	radiopass.click();
//
//	
//	WebElement continuebtn=driver.findElement(By.xpath("//button[text()='Continue']"));
//	waituntilvisible(continuebtn);
//	continuebtn.click();
//	try {
//		Thread.sleep(20000);
//	} catch (InterruptedException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	
//	
//	}
}




