package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import org.openqa.selenium.By;

public class UploadDocumentPage extends BasePage {

    public UploadDocumentPage(WebDriver driver) {
        super(driver);
    }

    // ===== LOCATORS =====

    // Upload Documents button (Dashboard)
    @FindBy(xpath = "//button[normalize-space()='Upload Documents']")
    private WebElement uploadDocumentsBtn;

    // Upload popup (for visibility check only)
    @FindBy(xpath = "//div[contains(@class,'MuiPaper-root')]")
    private WebElement uploadPopUp;

    // Hidden file input (KEY ELEMENT)
    @FindBy(xpath = "//input[@type='file']")
    private WebElement fileUploadInput;

    // Upload button inside popup
    @FindBy(xpath = "//button[normalize-space()='Upload']")
    private WebElement uploadBtn;
    
 // AI processed document type
    @FindBy(xpath = "//div[contains(@class,'MuiBox-root')]//div[contains(@class,'MuiPaper-root')]//div[position()=2]//div[position()=2]")
    private WebElement documentTypeText;

    // AI processed document category
    @FindBy(xpath = "(//div[contains(@class,'MuiPaper-root')]//div[contains(@class,'MuiBox-root')]//div)[last()]")
    private WebElement documentCategoryText;
    
  //File erro msg
  	 @FindBy(xpath = "//p[@class='MuiTypography-root MuiTypography-body1 css-zajr54']")
  	 private WebElement uploadErrorMessage;

    

    // ===== ACTION METHODS =====

    public void clickUploadDocumentsButton() {
        waitForClickable(uploadDocumentsBtn).click();
    }

    public boolean isUploadPopupDisplayed() {
        return uploadPopUp.isDisplayed();
    }

    public void uploadPdfFile(String filePath) {
        fileUploadInput.sendKeys(filePath);
    }

    public void clickUploadButton() {
        waitForClickable(uploadBtn).click();
    }
    
  

    public void verifyUploadedDocumentDate(
            String fileName,
            String expectedDate) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(120));

        // 1️⃣ Wait until document name appears (row created)
        By documentName = By.xpath("//p[@aria-label='" + fileName + "']");
        WebElement fileElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(documentName)
        );

        // 2️⃣ Get the complete document row
        WebElement documentRow = fileElement.findElement(
                By.xpath("./ancestor::div[contains(@class,'MuiGrid-container')]")
        );

        // 3️⃣ Wait until Date is populated (AI/rendering done)
     // 3️⃣ Wait until Date is populated (AI/rendering done)
        By dateLocator = By.xpath(".//p[@title]");
        wait.until(driver ->
                documentRow.findElements(dateLocator).size() >= 2 &&
                !documentRow.findElements(dateLocator).get(1).getText().trim().isEmpty()
        );


        // 4️⃣ Fetch Date
        // Order in SafeVault row:
        // index 0 → Type
        // index 1 → Date
        /*
        String actualDate = documentRow
                .findElements(By.xpath(".//p[@title]"))
                .get(1)
                .getText()
                .trim();
*/
        String actualDate = documentRow
                .findElements(By.xpath(".//p[@title]"))
                .stream()
                .map(WebElement::getText)
                .filter(text -> text.matches("\\d{2}/\\d{2}/\\d{4}"))
                .findFirst()
                .orElseThrow(() ->
                        new AssertionError("Date not found for file: " + fileName)
                );

        // 5️⃣ Assertion
        Assert.assertEquals(
                actualDate,
                expectedDate,
                "Document date mismatch"
        );
    }
    
    public void scrollToUploadErrorMessage() {
        scrollToElement(uploadErrorMessage);
    }

    public String getUploadErrorMessage() {
        waitForVisible(uploadErrorMessage);
        return uploadErrorMessage.getText();
    }
    
    public String printUploadErrorMessage(String erroMsg) {
        System.out.println(uploadErrorMessage.getText());
		return erroMsg;
    }




}
