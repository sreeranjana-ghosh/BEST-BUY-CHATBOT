package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchStore extends BasePage {
	@FindBy(id="input-<csi:text><csi:vars>$(csi.instances.shop.location-zip-code-form.v1.id)</csi:vars></csi:text>") WebElement search;
@FindBy(xpath="//button[@class='c-button c-button-secondary c-button-md location-zip-code-form-update-btn']") WebElement update;
	public SearchStore(WebDriver driver) {
		super(driver);
		
	}
	public WebElement storesearch() {
		return search;
		
	}
	public void clickzip(String code) {
		 waituntilvisible(search);
		 waituntilclickable(search);
		
		search.sendKeys(code);
		
	}
	public void update1() {
		waituntilvisible(update);
		 waituntilclickable(update);
		 update.click();
		
	}

}


