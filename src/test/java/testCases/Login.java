package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class Login extends BaseClass{
	@Test
	public void loginTest() throws InterruptedException {
		LoginPage l=new LoginPage(driver);
		l.navigateToSignInPage();
		l.loginToApplication();
		Assert.assertTrue(l.isAmazonLogoDisplayed());
	}
	
}
