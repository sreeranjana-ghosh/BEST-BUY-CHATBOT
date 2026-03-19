package com.testCases;
 
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pages.Account;
import com.pages.Address;
import com.pages.AieaClick;
import com.pages.Chatbot;
import com.pages.CheckBox;
import com.pages.FilterPage;
import com.pages.HomePage;
import com.pages.LogIn;
import com.pages.MakeStore;
import com.pages.SearchStore;
import com.pages.SelectCategory;
import com.pages.SelectCountry;
import com.pages.ShowResult;
import com.pages.StoreDetails;
import com.utils.ExtentManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.driverSetup.BaseStep;
 

public class test_01 {
	ExtentManager report=new ExtentManager();
	ExtentReports extent;
    ExtentTest test;
	WebDriver driver;
	SelectCountry selectCountry;
	HomePage homepage;
	Chatbot chatbot;
	AieaClick aiea;
	SearchStore search;
	SelectCategory searchcat;
	FilterPage filterpage;
	CheckBox checkbox;
	ShowResult showresult;
	MakeStore makestore;
	StoreDetails storedetails;
 
	
	@BeforeTest
	public void pageInitialize() throws InterruptedException {
		driver=BaseStep.chromedriver();
	    selectCountry = new SelectCountry(driver);
	   // selectCountry.clickCountry();
	   homepage=new HomePage(driver);
	   // homepage.clickaccount();
	   chatbot=new Chatbot(driver);
	   aiea=new AieaClick(driver);
	   search =new SearchStore(driver);
	   searchcat=new SelectCategory(driver);
	   filterpage=new FilterPage(driver);
	   checkbox =new CheckBox(driver);
	   showresult=new ShowResult(driver);
	   makestore = new MakeStore(driver);
	   extent = new ExtentReports();
	   storedetails=new StoreDetails(driver);
	  
}
	//-----------------------Test Cases 1---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:To click the country
	 */
	
  @Test
  public void addingCart() throws InterruptedException {
	  selectCountry.clickCountry();
  }

	//-----------------------Test Cases 2---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:To click the chatbot
	 */
	
  
 @Test(dataProvider = "data")
 
 public void addingCart1(String input) throws InterruptedException {
	  Thread.sleep(5000);
	 chatbot.clickChatbot(input);

 }
 
//-----------------------Test Cases 3---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:To click Store
	 */
 
 @Test
 public void addingCart2() throws InterruptedException {
	  Thread.sleep(20000);
//	 chatbot.clickChatbot();
	 aiea.clickaiea1();
	 Thread.sleep(1000);
     aiea.findstore();

 }
//-----------------------Test Cases 4---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Enter the valid zip code
	 	 */
 
 
 @Test
 public void addingCart3() throws InterruptedException, IOException {
	 File file= new File("src\\test\\java\\com\\parameters\\Object.properties");
		FileInputStream fis=new FileInputStream(file);
		Properties pro=new Properties();
		pro.load(fis);
		String code =pro.getProperty("code");
	 search.clickzip(code);
	 search.update1();

 }
 
//-----------------------Test Cases 5---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Choose category from dropdown
	 	 */
 
 @Test
 public void addingCart4() {
	 searchcat.selectCat();
 }
 
//-----------------------Test Cases 6---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Choose filterservices
	 	 */
 
 @Test
 public void addingCart5() {
	filterpage.clickfilter();
 }
 
 
//-----------------------Test Cases 7---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Select filter(multiple or single) by clicking checkboxes
	 	 */

 @Test
 public void addingCart6() throws InterruptedException {
	checkbox.clickApple();
	checkbox.clickAmazon();
 }
 
//-----------------------Test Cases 7---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Showing the result
	 	 */
 
 @Test
 public void addingCart7() {
	 showresult.ClickResult();
 }
 
//-----------------------Test Cases 8---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Make Another store as my store	 	
	  */
 
 @Test
 public void addingCart8() {
	 makestore.StoreResult();
 }
 
//-----------------------Test Cases 9---------------------------
	/* Created By: Sreeranjana Ghosh
	 * Reviewed By: Akasha
	 * Motive:Check the assert
	 	 */
 
 @Test
 public void addingCart9() throws InterruptedException {
	 storedetails.clickStore();
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    WebElement store = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='c-button-unstyled font-weight-medium' and text()='Northgate']")));
	    String actualtitle = store.getText().trim();
	    String expectedtitle = "Northgate";	    
	    Assert.assertEquals(actualtitle, expectedtitle, "Title mismatch");


 }


 @DataProvider
 public Object[][] data() {
   return new Object[][] {
     new Object[] { "Give The List of Products"}
   };
 }
 
 
 
}


 