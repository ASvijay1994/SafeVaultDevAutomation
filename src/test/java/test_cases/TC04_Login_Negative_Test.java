package test_cases;

import org.testng.annotations.Test;

import page_objects.LoginPage;
import test_base.BaseClass;

public class TC04_Login_Negative_Test  extends BaseClass{
	
	 @Test
	    public void loginWithIncorrectPassword() {
		 LoginPage loginPage = new LoginPage(driver);
		 loginPage.enterEmail(p.getProperty("InValidEmail"));
		 loginPage.enterPassword(p.getProperty("InValidPassword"));
		 loginPage.clickSignupLoginBtn();
		 loginPage.isErrorMessageDisplayed();
		 
		 
	 }
	

}
