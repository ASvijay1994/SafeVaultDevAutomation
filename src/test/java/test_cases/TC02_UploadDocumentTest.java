package test_cases;

import org.testng.annotations.Test;

import page_objects.LoginPage;
import page_objects.UploadDocumentPage;
import test_base.BaseClass;

public class TC02_UploadDocumentTest extends BaseClass {

    @Test
    public void uploadPdfDocumentTest() {

    	
    	LoginPage loginPage = new LoginPage(driver);
    	loginPage.enterEmail(p.getProperty("email"));
    	loginPage.enterPassword(p.getProperty("password"));
    	loginPage.clickSignupLoginBtn();
    	
    	// otp page
    	loginPage.enterEmailOtpField(p.getProperty("mobileOtp"));
    	loginPage.enterMobileOtpField(p.getProperty("emailOtp"));
    	loginPage.clickBtnVerify();
    	
        UploadDocumentPage uploadPage = new UploadDocumentPage(driver);

        // Step 1: Open upload popup
        uploadPage.clickUploadDocumentsButton();

        // Step 2: PDF file path (dynamic)
        String pdfFilePath = System.getProperty("user.dir")
                + "\\testData\\Payslip_Dec_2023.pdf";

        // Step 3: Upload PDF
        uploadPage.uploadPdfFile(pdfFilePath);

        // Step 4: Click Upload
        uploadPage.clickUploadButton();
        
        uploadPage.verifyUploadedDocumentDate(
                "Payslip_Dec_2023.pdf",
                "02/06/2026"
              /*  "FINANCIAL"*/
        );



        
    }
}
