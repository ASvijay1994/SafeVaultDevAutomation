package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;

public class TC5_RegisterExistingEmail  extends BaseClass {
	
	@Test()
	public void verifyRegisterExistingEmail()
	{
		LoginPage loginpage = new LoginPage(driver);
		 // Step 1: Click on Signup/Login button
		loginpage.clickSignupLoginBtn();
		  // Step 2: Enter new user details
		/*
		loginpage.enterNewName(p.getProperty("newName"));
		loginpage.enterNewEmail(p.getProperty("newEmail"));
		 // Step 3: Click signup
		loginpage.clickSignup();
		 // Step 4: Verify error message
		Assert.assertEquals(loginpage.getExistErrorMsg(), p.getProperty("existEmailMsg"),  
				"Error message mismatch!");
				*/
	}
	
	

}
