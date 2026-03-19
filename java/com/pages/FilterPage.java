package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FilterPage extends BasePage {
 @FindBy(xpath="//button[@data-cy='FilterByServicesComponent']") WebElement Filterbyservices;
	public FilterPage(WebDriver driver) {
		super(driver);
		
	}
//	public WebElement  pagefilter() {
//		return Filterbyservices;
//	}
	public void clickfilter() {
		waituntilvisible(Filterbyservices);
		   waituntilclickable(Filterbyservices);
		   Filterbyservices.click();
	}

}
