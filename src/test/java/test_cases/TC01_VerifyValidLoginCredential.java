package test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;

public class TC01_VerifyValidLoginCredential  extends BaseClass{

	@Test()
	public void verifyLoginFunctionality()
	{
    // login page 
	LoginPage loginPage = new LoginPage(driver);
	loginPage.enterEmail(p.getProperty("email"));
	loginPage.enterPassword(p.getProperty("password"));
	loginPage.clickSignupLoginBtn();
	
	// otp page
	loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
	loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
	loginPage.clickBtnVerify();
	
	// verify username visible or not
	Assert.assertEquals(p.getProperty("homePageName"), "Manage your important documents easily.");
	
	
	
	}
	
}
