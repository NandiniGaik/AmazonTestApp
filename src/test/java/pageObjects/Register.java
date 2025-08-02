package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.BasePage;

public class Register extends BasePage{

	public Register(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id=\"ap_email_login\"]")
	WebElement username;
	
	@FindBy(xpath="//input[@aria-labelledby=\"continue-announce\"]")
	WebElement continuebtn;
	
	@FindBy(xpath="//div[@id=\"intent-confirmation-container\"]//h1")
	WebElement newUserMsg;
	
	@FindBy(xpath="//input[@class=\"a-button-input\"]")
	WebElement proceedCreateAcc;
	
	
	
	public void setUsername(String user) {
		username.sendKeys(user);
	}
	
	public void clickContinue() {
		continuebtn.click();
	}
	
	public boolean isNewUserMsgDisplayed() {
		String text=newUserMsg.getText();
		return text.contains("Looks like you are new to Amazon");
	}
	
	public void clickProceedToCreateAccount() {
		proceedCreateAcc.click();
	}
	
	
}
