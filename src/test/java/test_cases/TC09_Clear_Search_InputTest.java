package test_cases;

import org.testng.annotations.Test;

import page_objects.DocumentPage;
import page_objects.LoginPage;
import test_base.BaseClass;

public class TC09_Clear_Search_InputTest extends BaseClass{
	
	
	@Test
	public void clearSearchInputTest() {

	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.enterEmail(p.getProperty("email"));
	    loginPage.enterPassword(p.getProperty("password"));
	    loginPage.clickSignupLoginBtn();

	    loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
	    loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
	    loginPage.clickBtnVerify();

	    DocumentPage documentPage = new DocumentPage(driver);

	    // 🔍 Search first
	    documentPage.searchDocument("Payslip");

	    // ❌ Clear search
	    documentPage.clearSearchInput();

	    // ✅ Validations
	    documentPage.verifySearchInputCleared();
	    documentPage.verifyDocumentListVisibleAfterClear();
	}


}
