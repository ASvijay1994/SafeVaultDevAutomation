package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;
import utilities.DataProvdersForLogin;

public class TC3_InValidLoginTest  extends BaseClass{
    
	@Test(dataProvider = "invalidUsers", dataProviderClass = DataProvdersForLogin.class, groups={"datadriven","Master"})
	public void verifyLoginFunctionality(String email, String password)
	{
		LoginPage loginPage = new LoginPage(driver);
		loginPage.clickSignupLoginBtn();
		loginPage.enterEmail(email);
		loginPage.enterPassword(password);
		loginPage.clickSignupLoginBtn();
		Assert.assertEquals(loginPage.getErrorMessage(),p.getProperty("expectedErrorMsg"),
				"Error message mismatch");

		
		
	}
	
	
}
