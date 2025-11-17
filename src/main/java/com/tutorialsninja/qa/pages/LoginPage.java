package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	@FindBy(id="input-email")
	private WebElement emailaddressfield;
	@FindBy(id="input-password")
	private WebElement passwordfield;
	@FindBy(xpath="//input[@value='Login']")
	private WebElement Loginbutton;
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement emailpasswordnotmatchingmessage;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void Enteremailaddress(String emailtext) {
		
		emailaddressfield.sendKeys(emailtext);
	}
	
public void Enterpassword(String passwordtext) {
		
	    passwordfield.sendKeys(passwordtext);
	}
public AccountPage clickonLoginButton() {
	Loginbutton.click();
	return new AccountPage(driver);
}

public String emailpasswordnotmatchingwarningmessage() {
	String warningtext = emailpasswordnotmatchingmessage.getText();
	return warningtext;
}

}
