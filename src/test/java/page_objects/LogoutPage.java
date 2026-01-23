package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class LogoutPage extends BasePage {
	
	public LogoutPage (WebDriver driver) {
		
		super(driver);
		
	}
	
	@FindBy(xpath="//a[text()=' Logout']")
	private WebElement logoutBtn;
	
	@FindBy (xpath="//a[normalize-space()='Signup / Login']")
	private WebElement signupLoginBtn;
	
	public void clickLogout()
	{
		waitForClickable(logoutBtn).click();
		// wait for a logged-out indicator (signup/login) to appear
		wait.until(ExpectedConditions.visibilityOf(signupLoginBtn));
	}
	
	// safe visibility checks for tests
	public boolean isLogOutButtonDisplay()
	{
		return isElementDisplayedSafe(logoutBtn);
	}
	
	public boolean isUserLoggedOut()
	{
		return isElementDisplayedSafe(signupLoginBtn);
	}

		
		
		
		
		
	
	
	
}
