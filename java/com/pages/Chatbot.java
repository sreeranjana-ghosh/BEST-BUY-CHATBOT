package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Chatbot extends BasePage  {
 @FindBy(xpath = "//img[@title='Best Buy Help']") WebElement helpLink1;
 @FindBy(id="chatMessage") WebElement textArea;
 //@FindBy(xpath="//*[@id=\"shop-blue-assist-78576506\"]/div/aside/div/div[2]/div[2]/div/div[2]/button/svg/path") WebElement send;
	public Chatbot(WebDriver driver) {
		super(driver);
		
	}
	public void clickChatbot() throws InterruptedException {
		helpLink1.click();
		textArea.click();
		textArea.sendKeys("give me list of products");
		textArea.sendKeys(Keys.ENTER);
		Thread.sleep(20000);
	}
	
	public void clickChatbot(String input) throws InterruptedException {
		helpLink1.click();
		textArea.click();
		textArea.sendKeys(input);
		textArea.sendKeys(Keys.ENTER);
		Thread.sleep(20000);
	}
	
public void sendMessage(String message) {
        if (message != null && !message.trim().isEmpty()) {
            textArea.sendKeys(message);
            textArea.sendKeys(Keys.ENTER); // or sendButton.click();
        } else {
            System.out.println("No message entered. Send icon will not be clicked.");
        }
        
    }


}
