package test_cases;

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
		loginPage.clickLoginButton();
		Assert.assertEquals(loginPage.getErrorMsg(),p.getProperty("expectedErrorMsg"),
				"Error message mismatch");

		
		
	}
	
	
}
