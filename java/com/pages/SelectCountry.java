package com.pages;
 
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;
 
public class SelectCountry extends BasePage {

	@FindBy(xpath="//a[@class='us-link']") WebElement country;

	WebDriver driver;

	public SelectCountry(WebDriver driver) {

		super(driver);

	}

	public WebElement usCountry() {

		return country;

	}
	
	public void clickCountry() {
		waituntilclickable(country);
		country.click();
		
	}

 
}

 