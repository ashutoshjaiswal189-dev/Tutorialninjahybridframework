package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;
	//objects
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement MyAccountDrpMenu;
	@FindBy(linkText="Login")
	private WebElement loginOption;
	@FindBy(linkText="Register")
	private WebElement registeroption;
	@FindBy(name="search")
	private WebElement Searchfield;
	@FindBy(xpath="//div[@id='search']/descendant::button")
	private WebElement Searchbutton;
	public Homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	//Actions
	public void clickonMyAccount() {
		MyAccountDrpMenu.click();
		
	}
	public LoginPage selectLoginoption() {
		loginOption.click();
		return new LoginPage(driver);
	}
	
	public RegisterPage selectRegisteroption() {
		registeroption.click();
		return new RegisterPage(driver);
		
	}
	public void enterproductinsearchoption(String productname) {
		Searchfield.sendKeys(productname);
		
	}
	public SearchPage clickonsearchbutton() {
		Searchbutton.click();
		return new SearchPage(driver);
	}

}
