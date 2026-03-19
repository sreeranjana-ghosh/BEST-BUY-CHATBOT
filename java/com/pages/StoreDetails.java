package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class StoreDetails extends BasePage{
	@FindBy(xpath="//button[@class='c-button-unstyled font-weight-medium' and text()='Northgate']") WebElement NorthGate;

	public StoreDetails(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	  public void clickStore() throws InterruptedException{
		   waituntilvisible(NorthGate);
		   waituntilclickable(NorthGate);
		 NorthGate.click();
		   //Thread.sleep(2000);
		   //  //button[@class='c-button-unstyled font-weight-medium' and text()='Northgate']
	   }

}
