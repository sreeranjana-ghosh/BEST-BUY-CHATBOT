package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SelectCategory extends BasePage{
	@FindBy(className = "tb-icon-wrapper") WebElement search;
	@FindBy(linkText="a/v cables and connectors") WebElement dropdown;
	public SelectCategory(WebDriver driver) {
		super(driver);
	}
	public void selectCat() {
		search.click();
		dropdown.click();
		
	}

}
