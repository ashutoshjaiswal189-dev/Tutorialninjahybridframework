package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorials.ninja.qa.base.Base;
import com.tutorialsninja.qa.pages.Homepage;
import com.tutorialsninja.qa.pages.SearchPage;

public class SearchTest extends Base {
	
	public WebDriver driver;
	SearchPage searchpage;
	@BeforeMethod
	public void setup()
	{
		driver= initializebrowserandopenapplicationURL(prop.getProperty("browser"));
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	@Test(priority=1)
	public void verifysearchwithexistingproduct() {
		Homepage homepage = new Homepage(driver);
		homepage.enterproductinsearchoption(dataprop.getProperty("validproduct"));
		searchpage = homepage.clickonsearchbutton();
		Assert.assertTrue(searchpage.displaystatusofHPvalidproduct());
		
	}
	@Test(priority=2,dependsOnMethods= {"verifysearchwithexistingproduct"})
	public void verifysearchwithinvalidgproduct() {
		Homepage homepage = new Homepage(driver);
		homepage.enterproductinsearchoption(dataprop.getProperty("Invalidproduct"));
		searchpage = homepage.clickonsearchbutton();
		
		String expectedmessage = "There is no product that matches the search criteria.";
		String actualmessage = searchpage.retrievenotproductmessage();
		Assert.assertEquals(actualmessage, expectedmessage);
	}
	@Test(priority=3)
	public void verifysearchwithnopproduct() {
		Homepage homepage = new Homepage(driver);
		searchpage = homepage.clickonsearchbutton();
		String expectedmessage = "There is no product that matches the search criteria.";
		String actualmessage = searchpage.retrievenotproductmessage();
		Assert.assertEquals(actualmessage, expectedmessage);
	}

}
