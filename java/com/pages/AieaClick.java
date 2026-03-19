package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AieaClick extends BasePage{
	
	@FindBy (xpath="//button[@aria-label='Your Store: Aiea']") WebElement Aiea;

	public AieaClick(WebDriver driver) {
		super(driver);
		
	}
	public WebElement clickaiea() {
		return Aiea;
		
	}
   public void clickaiea1() throws InterruptedException{
	   waituntilvisible(Aiea);
	   waituntilclickable(Aiea);
	   Aiea.click();
	   //Thread.sleep(2000);
	   
   }
   @FindBy(xpath = "//*[@id=\"store-loc-overlay\"]/div[1]/div/a") WebElement store;
   public void findstore() {
	   waituntilvisible(store);
	  
	   store.click();
	   
   }
   
   
}
