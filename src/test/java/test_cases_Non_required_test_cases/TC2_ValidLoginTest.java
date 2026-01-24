package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;

public class TC2_ValidLoginTest extends BaseClass{

	@Test()
	public void verifyLoginFunctionality()
	{
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickSignupLoginBtn();
		loginPage.enterEmail(p.getProperty("email"));
		loginPage.enterPassword(p.getProperty("password"));
		loginPage.clickSignupLoginBtn();
		Assert.assertTrue(loginPage.isUserLoggedIn(p.getProperty("username")),
		        "Username is not displayed or login failed!"
		    );
		
		
	}
	
	
}
