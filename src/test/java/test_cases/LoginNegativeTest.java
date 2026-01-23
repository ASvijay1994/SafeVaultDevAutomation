package test_cases;

import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;

public class LoginNegativeTest  extends BaseClass{
	
	 @Test
	    public void loginWithIncorrectPassword() {
		 LoginPage loginPage = new LoginPage(driver);
		 loginPage.enterEmail(p.getProperty("InValidEmail"));
		 loginPage.enterPassword(p.getProperty("InValidPassword"));
		 loginPage.clickSignupLoginBtn();
		 loginPage.isErrorMessageDisplayed();
		 
		 
	 }
	

}
