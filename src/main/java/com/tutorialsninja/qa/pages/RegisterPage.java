package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	@FindBy(id="input-firstname")
	private WebElement firstnamefield;
	@FindBy(id="input-lastname")
	private WebElement lastnamefield;
	@FindBy(id="input-email")
	private WebElement emailAddressField;
	@FindBy(id="input-telephone")
	private WebElement telephonefield;
	@FindBy(id="input-password")
	private WebElement passwordfield;
	@FindBy(id="input-confirm")
	private WebElement passwordconfirmfield;
	@FindBy(name="agree")
	private WebElement privacypolicyfield;
	@FindBy(xpath="//input[@class='btn btn-primary']")
	private WebElement continuebutton;
	@FindBy(xpath="//input[@name='newsletter'][@value='1']")
	private WebElement yesNewsletteroption;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement duplicateemailaddresswarning;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement privacypolicywarning;
	@FindBy(xpath="//input[@id='input-firstname']/following-sibling::div")
	private WebElement firstnamewarning;
	@FindBy(xpath="//input[@id='input-lastname']/following-sibling::div")
	private WebElement lastnamewarning;
	@FindBy(xpath="//input[@id='input-email']/following-sibling::div")
	private WebElement emailaddresswarning;
	@FindBy(xpath="//input[@id='input-telephone']/following-sibling::div")
	private WebElement telephonewarning;
	@FindBy(xpath="//input[@id='input-password']/following-sibling::div")
	private WebElement passwordwarning;
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public String retrieveprivacypolicywarning() {
		
		String Privacypolicywarning = privacypolicywarning.getText();
		return Privacypolicywarning;
	}
	
    public String retrievefirstnamewarning() {
		
		String Firstnamewarning = firstnamewarning.getText();
		return Firstnamewarning;
	}
    public String retrievelastnamewarning() {
		
		String Lastnamewarning = lastnamewarning.getText();
		return Lastnamewarning;
	}
    public String retrieveemailaddresswarning() {
		
		String EmailAddresswarning = emailaddresswarning.getText();
		return EmailAddresswarning;
	}
    public String retrievetelephonewarning() {
		
		String Telephonewarning = telephonewarning.getText();
		return Telephonewarning;
	}
    public String retrievepasswordwarning() {
		
		String Passwordwarning = passwordwarning.getText();
		return Passwordwarning;
    }
	public void enterfirstname(String firstnametext) {
		firstnamefield.sendKeys(firstnametext);
	}
	public void enterlastname(String lastnametext) {
		lastnamefield.sendKeys(lastnametext);
		
		}
	public void enteremailaddress(String emailtext) {
		emailAddressField.sendKeys(emailtext);
		
	}
	public void entertelephone(String telephoneno) {
		telephonefield.sendKeys(telephoneno);
	}
	public void enterpassword(String passwordtext) {
		passwordfield.sendKeys(passwordtext);
	}
	public void enterconfirmpassword(String confirmpasswordtext) {
		passwordconfirmfield.sendKeys(confirmpasswordtext);
		
	}
	public void selectprivacypolicy() {
		privacypolicyfield.click();
		
	}
	public AccountSuccesspage selectoncontinuebutton() {
		continuebutton.click();
		return new AccountSuccesspage(driver); 
	}
	public void selectyesnewsletteroption() {
		yesNewsletteroption.click();
		
	}
	public String retrieveduplicateemailaddresswarning() {
		String Duplicateemailaddresswarning=duplicateemailaddresswarning.getText();
		return Duplicateemailaddresswarning;                
	}

}
