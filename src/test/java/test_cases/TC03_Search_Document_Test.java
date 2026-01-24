package test_cases;

import org.testng.annotations.Test;

import page_objects.DocumentPage;
import page_objects.LoginPage;
import test_base.BaseClass;

public class TC03_Search_Document_Test extends BaseClass {

    @Test
    public void searchDocumentWithValidKeyword() {

    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.enterEmail(p.getProperty("email"));
    	loginPage.enterPassword(p.getProperty("password"));
    	loginPage.clickSignupLoginBtn();
    	
    	// otp page
    	loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
    	loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
    	loginPage.clickBtnVerify();
    	
    	
        DocumentPage documentPage = new DocumentPage(driver);

        // 🔍 Search with valid keyword
        documentPage.searchDocument("Payslip");

        // ✅ Verify result
        documentPage.verifyDocumentPresent("Payslip_Dec_2023.pdf");
    }
}
