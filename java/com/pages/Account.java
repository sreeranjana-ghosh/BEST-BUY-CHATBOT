package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Account extends BasePage  {
	@FindBy(linkText ="Account Settings") WebElement accountSetting;
	WebDriver driver;

	public Account(WebDriver driver) {
		super(driver);
		
	}
	public WebElement settingacc() {
		return accountSetting;
		
	}
	public void clickaccountSetting() {
		waituntilclickable( accountSetting);
		accountSetting.click();
		
	}

	
}
