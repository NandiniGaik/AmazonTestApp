package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.BaseClass;
import testBase.BasePage;

public class LoginPage extends BasePage{

	String username = System.getenv("AMZ_USER");
    String password = System.getenv("AMZ_PASSWORD");
    
    @FindBy(xpath="//input[@class=\"a-button-input\"]")
    WebElement continuebtn;
    
    @FindBy(xpath="//input[@id=\"signInSubmit\"]")
    WebElement signIn;
    
    @FindBy(xpath="//span[@class=\"nav-sprite nav-logo-base\"]")
    WebElement amzlogo;
    
	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public void navigateToSignInPage() {
		HomePage hp=new HomePage(driver);
		hp.clickAccountList();
	}
	
	public void loginToApplication() throws InterruptedException {
		BaseClass bc=new BaseClass();
		bc.enterValueInDynamicInput("email", username);
		continuebtn.click();
		//Thread.sleep(2000);
		bc.enterValueInDynamicInput("password", password);
		signIn.click();
	}
	
	public boolean isAmazonLogoDisplayed() {
		return amzlogo.isDisplayed();
	}
	
}
