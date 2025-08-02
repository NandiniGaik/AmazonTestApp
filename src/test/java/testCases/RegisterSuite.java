package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Register;
import testBase.BaseClass;

public class RegisterSuite extends BaseClass{
	
	@Test(groups= {"Sanity"})
	public void RegisterNewUserTest() {
		
		HomePage hp=new HomePage(driver);
		hp.clickAccountList();
		//hp.clickRegister();
		
		Register reg=new Register(driver);
		reg.setUsername(generateRandomString()+"@gmail.com");
		reg.clickContinue();
		if(reg.isNewUserMsgDisplayed());
		{
			reg.clickProceedToCreateAccount();
			enterValueInDynamicInput("email",generateRandomNumber());
			enterValueInDynamicInput("customerName","TestAccount");
			enterValueInDynamicInput("password",generateAlphaNumberic());
			
		}
		
	}

}
