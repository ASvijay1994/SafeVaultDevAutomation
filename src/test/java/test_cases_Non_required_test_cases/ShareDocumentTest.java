package test_cases_Non_required_test_cases;

import org.testng.annotations.Test;

import page_objects.DocumentPage;
import page_objects.LoginPage;
import test_base.BaseClass;

public class ShareDocumentTest extends BaseClass {

    @Test
    public void shareDocumentWithFamilyMember() {

    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.enterEmail(p.getProperty("email"));
    	loginPage.enterPassword(p.getProperty("password"));
    	loginPage.clickSignupLoginBtn();
    	
    	// otp page
    	loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
    	loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
    	loginPage.clickBtnVerify();
    	
    	
    	
        DocumentPage documentPage = new DocumentPage(driver);

        // 👨‍👩‍👧 Share document
        documentPage.shareDocumentWithFamilyMember();
    }
}
