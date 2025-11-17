package com.tutorialsninja.qa.testcases;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorials.ninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.Homepage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilies;

public class LoginTest extends Base {
	public LoginTest() {
		super();
	}
	public WebDriver driver;
	LoginPage loginpage;
	@BeforeMethod
	public void setup()
	{
		driver= initializebrowserandopenapplicationURL(prop.getProperty("browser"));
		Homepage homepage = new Homepage(driver);
		homepage.clickonMyAccount();
		loginpage = homepage.selectLoginoption();
		
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	@Test(priority=1,dataProvider="validcredentials")
	public void verifyLoginwithValidcredentials(String emailaddress,String password)
	{
		
		loginpage.Enteremailaddress(emailaddress);
		loginpage.Enterpassword(password);
		AccountPage accountpage= loginpage.clickonLoginButton();
		Assert.assertTrue(accountpage.getdisplayedityouraccountinformationoption());
		driver.quit();
		

	}
	@DataProvider(name="validcredentials")
	public Object[][] supplyTestData() {
		 Object[][] data = 	Utilies.getTestdatafromexcel("Login");
		 return data;
				 
		 
	}
	
	
	@Test(priority=2)
	public void loginwithinvalidcredentials()
	{
		
		loginpage.Enteremailaddress(Utilies.generateEmailtimestamp());
		loginpage.Enterpassword(dataprop.getProperty("invalidPassword"));
		loginpage.clickonLoginButton();
		String actualwarningmessage = loginpage.emailpasswordnotmatchingwarningmessage();
		String expectedwarningmessage = dataprop.getProperty("emailpasswordwarningmessage");
		Assert.assertTrue(actualwarningmessage.contains(expectedwarningmessage),"Expected warning message is not displayed");
		
		driver.quit();
		
	}
	@Test(priority=3)
	public void VerifyLoginwithinvalidemailandvalidpassword()
	{
		
		loginpage.Enteremailaddress(Utilies.generateEmailtimestamp());
		loginpage.Enterpassword(prop.getProperty("password"));
		loginpage.clickonLoginButton();
		String actualwarningmessage = loginpage.emailpasswordnotmatchingwarningmessage();
		String expectedwarningmessage = dataprop.getProperty("emailpasswordwarningmessage");
		Assert.assertTrue(actualwarningmessage.contains(expectedwarningmessage),"Expected warning message is not displayed");
		
		
	}
	@Test(priority=4)
	public void VerifyLoginwithvalidemailandinvalidpassword()
	{
		
		loginpage.Enteremailaddress(prop.getProperty("emailaddress"));
		loginpage.Enterpassword(dataprop.getProperty("invalidPassword"));
		loginpage.clickonLoginButton();
		String actualwarningmessage = loginpage.emailpasswordnotmatchingwarningmessage();
		String expectedwarningmessage = dataprop.getProperty("emailpasswordwarningmessage");
		Assert.assertTrue(actualwarningmessage.contains(expectedwarningmessage),"Expected warning message is not displayed");
		
		
	}
	@Test(priority=5)
	public void VerifyLoginwithoutemailandpassword()
	{
	
		
		loginpage.clickonLoginButton();
		String actualwarningmessage = loginpage.emailpasswordnotmatchingwarningmessage();
		String expectedwarningmessage = dataprop.getProperty("emailpasswordwarningmessage");
		Assert.assertTrue(actualwarningmessage.contains(expectedwarningmessage),"Expected warning message is not displayed");
		
		
	}
	

}
