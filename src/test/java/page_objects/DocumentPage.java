package page_objects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class DocumentPage extends BasePage {

    public DocumentPage(WebDriver driver) {
        super(driver);
    }

    // 🔍 Search box
    @FindBy(xpath = "//input[@placeholder='Search Documents...']")
    private WebElement searchInput;

    // 👨‍👩‍👧 Share button (row level)
    @FindBy(xpath = "//p[normalize-space()='Share']")
    private WebElement shareButton;
   
    @FindBy(xpath = "@FindBy(xpath = \"//button[@aria-label='Share document']\")\r\n"
    		+ "    private WebElement shareButton;")
    private WebElement threeDots;

    // Family member checkbox
    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement familyMemberCheckbox;
    
    // Family member checkbox
     @FindBy(xpath = "div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiSelect-root css-69io8r']//div[@role='combobox']")
    private WebElement dropdownFamilyProfileName;
     
   //Family member name
     @FindBy(xpath = "//li[@role='option']")
     private WebElement FamilyProfileName;
     
   //Enter Full Name
     @FindBy(xpath = "//div[@class='MuiBox-root css-yd8sa2']//div[1]//div[1]//div[1]")
     private WebElement EnterFullName;
     
   // Enter phone number
     @FindBy(xpath = "//input[@id='_r_8l_']")
     private WebElement EnterPhoneNumber;
     
     //Enter Email ID
     @FindBy(xpath = "//input[@id='_r_8m_']")
     private WebElement EnterEmailID;
     
    
    // Share confirm button
    @FindBy(xpath = "//button[normalize-space()='Share']")
    private WebElement confirmShareButton;

    // Success message
    @FindBy(xpath = "//div[contains(text(),'shared successfully')]")
    private WebElement shareSuccessMessage;
    
  //File erro msg
  	 @FindBy(xpath = "//p[@class='MuiTypography-root MuiTypography-body1 css-zajr54']")
  	 private WebElement fileErrorMessage;

  	// 📄 Document row (generic – used for validation)
  	@FindBy(xpath = "//p[@aria-label]")
  	private WebElement anyDocument;
  	
    // ❌ No suggestion message (search dropdown)
  	@FindBy(xpath = "//p[contains(text(),'No suggestions found')]")
  	private WebElement noSuggestionsMessage;

  	// ❌ No matching documents message (page level)
  	@FindBy(xpath = "//p[contains(text(),'No matching documents found')]")
  	private WebElement noMatchingDocumentsMessage;


    // ===================== SEARCH =====================

  

  	public void searchDocument(String keyword) {
  	    WebElement input = waitForVisible(searchInput);
  	    input.clear();
  	    input.sendKeys(keyword);
  	    input.sendKeys(Keys.ENTER);   // 🔑 REQUIRED
  	}


    public void verifyDocumentPresent(String fileName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        By documentName = By.xpath("//p[@aria-label='" + fileName + "']");

        WebElement document = wait.until(
                ExpectedConditions.visibilityOfElementLocated(documentName)
        );

        Assert.assertTrue(document.isDisplayed(),
                "Document not found after search");
    }

    // ===================== SHARE =====================

    public void shareDocumentWithFamilyMember() {
        
    	waitForClickable(threeDots).click();
    	
        waitForClickable(shareButton).click();

        waitForClickable(dropdownFamilyProfileName).click();
        
        waitForClickable(FamilyProfileName).click();
        
        waitForClickable(confirmShareButton).click();

        waitForVisible(shareSuccessMessage);

        Assert.assertTrue(
                shareSuccessMessage.isDisplayed(),
                "Document share failed"
        );
    }
    
    public void clearSearchInput() {
        WebElement input = waitForVisible(searchInput);
        input.click();
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.DELETE);
    }


    public void verifySearchInputCleared() {
        wait.until(driver ->
            searchInput.getAttribute("value").isEmpty()
        );

        Assert.assertTrue(
            searchInput.getAttribute("value").isEmpty(),
            "Search input is not cleared"
        );
    }


    public void verifyDocumentListVisibleAfterClear() {
        Assert.assertTrue(
                isElementDisplayedSafe(anyDocument),
                "Document list is not visible after clearing search"
        );
    }
    
//    public void verifyNoSuggestionsFound() {
//        waitForVisible(noSuggestionsMessage);
//        Assert.assertTrue(
//                noSuggestionsMessage.isDisplayed(),
//                "'No suggestions found' message is not displayed"
//        );
//    }
    
    
    public void verifyNoMatchingDocumentsFound() {
        waitForVisible(noMatchingDocumentsMessage);
        Assert.assertTrue(
                noMatchingDocumentsMessage.isDisplayed(),
                "'No matching documents found' message is not displayed"
        );
    }

    
    
    

    
    
    

    
    
}
