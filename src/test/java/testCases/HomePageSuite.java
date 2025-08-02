package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class HomePageSuite extends BaseClass	{

	@Test(groups= {"sanity","regression"})
	public void VerifyHomePageSections() throws InterruptedException {
		HomePage hp=new HomePage(driver);
		Assert.assertTrue(hp.isLogoDisplayed());
		Assert.assertTrue(hp.isLocationDisplayed());
		Assert.assertTrue(hp.isSearchboxDisplayed());	
		Assert.assertTrue(hp.isSignInDisplayed());
	}
	
	
	
	
	
}
