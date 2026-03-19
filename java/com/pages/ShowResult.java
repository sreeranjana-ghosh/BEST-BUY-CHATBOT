package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShowResult extends BasePage {
	@FindBy(xpath = "//button[@class='c-button c-button-secondary c-button-md show-results-btn']")
	WebElement showresults;

	public ShowResult(WebDriver driver) {
		super(driver);

	}

	public void ClickResult() {
		waituntilvisible(showresults);
		waituntilclickable(showresults);
		showresults.click();
	}

}
