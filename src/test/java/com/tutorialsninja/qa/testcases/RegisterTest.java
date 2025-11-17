package com.tutorialsninja.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorials.ninja.qa.base.Base;
import com.tutorialsninja.qa.pages.AccountSuccesspage;
import com.tutorialsninja.qa.pages.Homepage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilies;

public class RegisterTest extends Base{
	public WebDriver driver;
	RegisterPage registerpage;
	AccountSuccesspage accountsuccesspage;
	@BeforeMethod
	public void setup() {
		driver= initializebrowserandopenapplicationURL(prop.getProperty("browser"));
		Homepage homepage = new Homepage(driver);
		homepage.clickonMyAccount();
		registerpage = homepage.selectRegisteroption();
		
	}
	@AfterMethod
	public void teardown() {
		driver.quit();		
	}
	@Test(priority=1)
	public void  verifyRegisteringAccountwithmandatoryField()
	{
		
		registerpage.enterfirstname(dataprop.getProperty("firstname"));
		registerpage.enterlastname(dataprop.getProperty("lastname"));
		registerpage.enteremailaddress(Utilies.generateEmailtimestamp());
		registerpage.entertelephone(dataprop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("password"));
		registerpage.enterconfirmpassword(prop.getProperty("password"));
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.selectoncontinuebutton();
		String expectedmessage = (dataprop.getProperty("AccountsuccessffulycreatedHeading"));
		String actualmessage = accountsuccesspage.retrieveAccountsuccesspageheading();
		Assert.assertEquals(actualmessage,expectedmessage);
		
				
				
	}
	@Test(priority=2)
	public void verifyRegisteringAccountwithmandatoryAllField()
	{
		
		registerpage.enterfirstname(dataprop.getProperty("firstname"));
		registerpage.enterlastname(dataprop.getProperty("lastname"));
		registerpage.enteremailaddress(Utilies.generateEmailtimestamp());
		registerpage.entertelephone(dataprop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("password"));
		registerpage.enterconfirmpassword(prop.getProperty("password"));
		registerpage.selectyesnewsletteroption();
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.selectoncontinuebutton();
		String expectedmessage = (dataprop.getProperty("AccountsuccessffulycreatedHeading"));
		String actualmessage = accountsuccesspage.retrieveAccountsuccesspageheading();
		Assert.assertEquals(actualmessage,expectedmessage);
		
		
	}
	@Test(priority=3)
	public void verifyRegisteringAccountwithexistingemailaddress()
	{
		
		
		registerpage.enterfirstname(dataprop.getProperty("firstname"));
		registerpage.enterlastname(dataprop.getProperty("lastname"));
		registerpage.enteremailaddress(prop.getProperty("emailaddress"));
		registerpage.entertelephone(dataprop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("password"));
		registerpage.enterconfirmpassword(prop.getProperty("password"));
		registerpage.selectyesnewsletteroption();
		registerpage.selectprivacypolicy();
		registerpage.selectoncontinuebutton();
		String emailexpectedwarning = (dataprop.getProperty("duplicateemailwarning"));
		String actualwarning = registerpage.retrieveduplicateemailaddresswarning();
		Assert.assertEquals(actualwarning,emailexpectedwarning);
	}
	@Test(priority=4)
	public void verifyRegisteringAccountwithoutfillanydetails()
	{
		
		registerpage.selectoncontinuebutton();
		String privacypolicyexpectedwarning = (dataprop.getProperty("privacypolicywarning"));
		String actualwarning = registerpage.retrieveprivacypolicywarning();
		Assert.assertEquals(actualwarning,privacypolicyexpectedwarning);
		String firstnameexpectednamewarningmessage = (dataprop.getProperty("firstnamewarning"));
		String actualnamewarningmessage=registerpage.retrievefirstnamewarning();
		Assert.assertEquals(actualnamewarningmessage,firstnameexpectednamewarningmessage);
		String lastnameexpectedwarningmessage = (dataprop.getProperty("lastnamewarning"));
		String actuallastnamewarningmessage=registerpage.retrievelastnamewarning();
		Assert.assertEquals(actuallastnamewarningmessage,lastnameexpectedwarningmessage);
		String actualemailwarningmessage=registerpage.retrieveemailaddresswarning();
		Assert.assertEquals(actualemailwarningmessage,(dataprop.getProperty("emailwarningmessage")));
		String actualtelephonewarningmessage=registerpage.retrievetelephonewarning();
		Assert.assertEquals(actualtelephonewarningmessage,(dataprop.getProperty("telephonewarningmessage")));
		String actualpasswordwarningmessage=registerpage.retrievepasswordwarning();
		Assert.assertEquals(actualpasswordwarningmessage,(dataprop.getProperty("passwordwarningmessage")));
	}

}
