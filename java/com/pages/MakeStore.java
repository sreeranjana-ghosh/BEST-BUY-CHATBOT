package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MakeStore extends  BasePage {
@FindBy(xpath="//button[contains(@class, 'make-this-your-store')]")WebElement Makethisyourstore;
	public MakeStore(WebDriver driver) {
		super(driver);
		
	}
	public void StoreResult() {
		waituntilvisible(Makethisyourstore);
		waituntilclickable(Makethisyourstore);
		Makethisyourstore.click();
	}

}
