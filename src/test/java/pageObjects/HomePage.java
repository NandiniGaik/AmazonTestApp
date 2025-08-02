package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//a[@aria-label='Amazon.in']")
	WebElement logoAmazonLoc;
	
	@FindBy(xpath="//div[@id='nav-global-location-slot']")
	WebElement locationLoc;
	
	@FindBy(xpath="//input[@id=\"twotabsearchtextbox\"]")
	WebElement searchboxLoc;
	
	@FindBy(xpath="//div[@id='nav-link-accountList']")
	WebElement AccountListLoc;

	@FindBy(xpath="//div[@id=\"nav-flyout-ya-signin\"]")
	WebElement SignInLoc;
	
	@FindBy(xpath="//a[@aria-label=\"New to Amazon? Start here to create an account\"]")
	WebElement registerLoc;
	
	public boolean isLogoDisplayed() {
		return logoAmazonLoc.isDisplayed();
	}
	
	public boolean isLocationDisplayed() {
		return locationLoc.isDisplayed();
	}
	
	public boolean isSearchboxDisplayed() {
		return searchboxLoc.isDisplayed();
	}
	
	public boolean isSignInDisplayed() throws InterruptedException {
		Actions act=new Actions(driver);
		act.moveToElement(AccountListLoc).perform();
		Thread.sleep(7000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(SignInLoc));
		return SignInLoc.isDisplayed();
	}
	
	public void clickAccountList() {
		AccountListLoc.click();
	}
	public void clickSignIn() {
		SignInLoc.click();
	}
	
	public void clickRegister() {
		registerLoc.click();
	}
}
