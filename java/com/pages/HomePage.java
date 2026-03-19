package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	@FindBy(id ="account-menu-account-button") WebElement account;
	WebDriver driver;
	

	public HomePage(WebDriver driver) {
		super(driver);
		
		
	}
	
	public WebElement pagehome() {

		return account;

	}
	public void clickaccount() {
		waituntilclickable(account);
		account.click();
		
	}
	
}
