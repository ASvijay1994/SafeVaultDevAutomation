package test_cases;

import org.testng.annotations.Test;

import page_objects.DocumentPage;
import page_objects.LoginPage;
import test_base.BaseClass;

public class TC07Search_Document_With_PartialKeyword extends BaseClass{
	
	@Test
	public void searchDocumentWithPartialKeyword() {

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.enterEmail(p.getProperty("email"));
	    loginPage.enterPassword(p.getProperty("password"));
	    loginPage.clickSignupLoginBtn();

	    loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
	    loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
	    loginPage.clickBtnVerify();

	    DocumentPage documentPage = new DocumentPage(driver);

	    // 🔍 Partial keyword search
	    documentPage.searchDocument("Pay");

	    // ✅ Validation
	    documentPage.verifyDocumentPresent("Payslip_Dec_2023.pdf");
	}


}
