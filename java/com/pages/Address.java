package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Address extends BasePage{
	@FindBy(linkText="Addresses") WebElement address;
	WebDriver driver;

	public Address(WebDriver driver) {
		super(driver);
		
	}
	public WebElement pageAddress() {

		return address;

	}
	public void clickaddress() throws InterruptedException {
		Thread.sleep(10000);
		
		address.click();
		
	}
	
	
}
