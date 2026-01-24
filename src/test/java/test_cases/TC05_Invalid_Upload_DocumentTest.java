package test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.LoginPage;
import page_objects.UploadDocumentPage;
import test_base.BaseClass;

public class TC05_Invalid_Upload_DocumentTest extends BaseClass {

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

    	    // Step 2: Invalid file path
    	    String pdfFilePath = System.getProperty("user.dir")
    	            + "\\testData\\Git-2.52.0-64-bit.exe";

    	    // Step 3: Upload invalid file
    	    uploadPage.uploadPdfFile(pdfFilePath);

    	    // Step 4: Scroll to error message (REQUIREMENT)
    	    uploadPage.scrollToUploadErrorMessage();

    	    // Step 5: Fetch error message
    	    String errorMsg = uploadPage.getUploadErrorMessage();

    	    // Step 6: Fail test case intentionally
    	    Assert.fail("Invalid upload error displayed: " + errorMsg);
            
    	    //Upload maximum allowed file size also complete in this test script.
    	    uploadPage.printUploadErrorMessage(errorMsg);
        



        
    }
}
