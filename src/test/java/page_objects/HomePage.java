package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage (WebDriver driver) {
		
		super(driver);
		
	}
	
	//locator
	
	@FindBy(xpath="//div[@class='footer-widget']")
	private WebElement footer;
	
	@FindBy(xpath="//h2[normalize-space()='Subscription']")
	private WebElement subscriptionText;
	
	@FindBy(xpath="//input[@id='susbscribe_email']")
	private WebElement emailField;
	
	@FindBy(xpath="//button[@id='subscribe']")
	private WebElement subscribeBtn;
	
//	@FindBy(xpath="//div[text()='You have been successfully subscribed!']")
//	private WebElement subscriptionSuccessMsgLocator;
	
	private By subscriptionSuccessMsgLocator = 
			By.xpath("//div[@class='alert-success alert']");
	
	
	
	
	//methode
	
	public void scrollFooter()
	{
		scrollToElement(footer);
	}
	
	  // stable header -> use WebElement helper
    public String getSubscriptionText() {
        return getElementText(subscriptionText);   // calls WebElement overload
    }
	
	
	public void enterEmail(String email)
	{
		emailField.clear();
		emailField.sendKeys(email);
	}
	
	public void clickSubscribeBtn ()
	{
		subscribeBtn.click();
	}
	   // transient alert -> use By + 'present' wait type
    public String getSubscriptionSuccessMessage() {
        return getElementText(subscriptionSuccessMsgLocator, "present");
    }

}

