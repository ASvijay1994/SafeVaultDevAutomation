package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends BasePage {
	
	public LoginPage (WebDriver driver) {
		
		super(driver);
		
	}
	//locators for login
	@FindBy (xpath="//button[@type='submit' and normalize-space()='Login']")
	WebElement btnLogin;
	
	@FindBy(xpath="//input[@id='userIdentifier']")
	WebElement loginEmailField;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement passwordLoginField;
	
	//otp verification
	@FindBy(xpath="//input[@id='_r_5_']")
	WebElement mobileOtpField;
	
	@FindBy(xpath="//input[@id='_r_6_']")
	WebElement emailOtpField;
	
	@FindBy(xpath="//button[normalize-space()='Verify']")
	WebElement btnVerify;
	
	//home page web element
	@FindBy(xpath="//h1[normalize-space()='Welcome vijay!']")
	WebElement homePageText;
	
	//error message
	 @FindBy(xpath = "//div[contains(text(),'User not found')]")
	 private WebElement errorMessage;
	 
	//File erro msg
	 @FindBy(xpath = "//p[@class='MuiTypography-root MuiTypography-body1 css-zajr54']")
	 private WebElement fileErrorMessage;
	
	
	//iswebelement login 
	 @FindBy(xpath = "//span[@class='username']")
	 private WebElement loggedInUsername;

     //SignUp BTN
	 @FindBy(id = "signupBtn")
	 private WebElement signUpBtn;

	 
	 
	 
	
	
	
	
	
	//methods
	//login field
	public void clickSignupLoginBtn ()
	{
		waitForClickable(btnLogin).click();
	}
	
	public void enterEmail(String email)
	{
		loginEmailField.sendKeys(email);
	}
	
	public void enterPassword(String password)
	{
		passwordLoginField.sendKeys(password);
	}
	
	// otp page actions
	public void enterMobileOtpField(String email)
	{
		mobileOtpField.sendKeys(email);
	}
	
	public void enterEmailOtpField(String email)
	{
		emailOtpField.sendKeys(email);
	}
	
	//btnVerify
	public void clickBtnVerify ()
	{
		waitForClickable(btnVerify).click();
	}
	
	//home page methode
	public void visibleHomePageText (String ele)
	{
		waitForInvisibility(homePageText);
	}
	
	public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }
    
    
    
    public boolean isUserLoggedIn(String expectedUsername) {
        try {
            return loggedInUsername.getText().equalsIgnoreCase(expectedUsername);
        } catch (Exception e) {
            return false;
        }
        
        
        
        
    }

	
    public boolean isSignUpBtnDisplay() {
        try {
            return signUpBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
    
	
	

	
	

	
	
	
	
	
	
	
	
	
	

}
