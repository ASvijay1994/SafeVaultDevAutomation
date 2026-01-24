package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import page_objects.LogoutPage;
import test_base.BaseClass;

public class TC4_LogoutUser extends BaseClass {
	@Test()
	public void verifyLogOutFunctionality()
	{
		LoginPage loginPage = new LoginPage(driver);
		Assert.assertTrue(loginPage.isSignUpBtnDisplay(),"Signup button not visible on landing page");
		loginPage.clickSignupLoginBtn();
		loginPage.enterEmail(p.getProperty("email"));
		loginPage.enterPassword(p.getProperty("password"));
		loginPage.clickSignupLoginBtn();
		Assert.assertTrue(loginPage.isUserLoggedIn(p.getProperty("username")),
		        "Username is not displayed or login failed!"
		    );
		
		LogoutPage logoutpage = new LogoutPage(driver);
		logoutpage.clickLogout();
		 Assert.assertTrue(logoutpage.isUserLoggedOut(),
	                "User is not logged out successfully!");
	}

}
