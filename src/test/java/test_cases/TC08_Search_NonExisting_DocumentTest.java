package test_cases;

import org.testng.annotations.Test;

import page_objects.DocumentPage;
import page_objects.LoginPage;
import test_base.BaseClass;

public class TC08_Search_NonExisting_DocumentTest extends BaseClass {

    @Test
    public void searchNonExistingDocumentTest() {

        // 🔐 Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(p.getProperty("email"));
        loginPage.enterPassword(p.getProperty("password"));
        loginPage.clickSignupLoginBtn();

        loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
        loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
        loginPage.clickBtnVerify();

        // 📄 Document page
        DocumentPage documentPage = new DocumentPage(driver);

        // 🔍 Search non-existing keyword
        documentPage.searchDocument("Abhijeet");

        // ✅ Validations
        //documentPage.verifyNoSuggestionsFound();
        documentPage.verifyNoMatchingDocumentsFound();
        
    }
}
