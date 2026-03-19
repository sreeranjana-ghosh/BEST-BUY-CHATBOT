package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckBox extends BasePage {
@FindBy(id="service-checkbox-Apple Shop") WebElement AppleShop;
@FindBy(xpath="//input[@value='Amazon Alexa Experience']") WebElement AmazonAlexaExperience;
	public CheckBox(WebDriver driver) {
		super(driver);
		
	}
	public void clickApple() {
		waituntilvisible(AppleShop);
		   waituntilclickable(AppleShop);
		   AppleShop.click();
	}
	
	public void clickAmazon() throws InterruptedException {
		Thread.sleep(1000);
		waituntilvisible(AmazonAlexaExperience);
		   waituntilclickable(AmazonAlexaExperience);
		   AmazonAlexaExperience.click();
	}


	
   
}
