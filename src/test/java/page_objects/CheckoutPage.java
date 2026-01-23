package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {
	
	public CheckoutPage (WebDriver driver) {
		
		super(driver);
		
	}
	
	//locator
	@FindBy(xpath="//a[text()=' Cart']")
	private WebElement CartBtn;
	
	
	@FindBy(xpath="//div[@class='footer-widget']")
	private WebElement footer;
	
	@FindBy(xpath="//h2[normalize-space()='Subscription']")
	private WebElement Subscription;
	
	@FindBy(xpath="//input[@id='susbscribe_email']")
	private WebElement SubscriptionEmailField;
	
	@FindBy(xpath="//button[@id='subscribe']")
	private WebElement SubscriptionBtn;
	
//	@FindBy(xpath="//div[@class='alert-success alert']")
//	private WebElement SuccessfulMsg;
	
	private By SuccessfulMsg = 
			By.xpath("//div[@class='alert-success alert']");
	
	//methode 
	
	public void clickCartBtn()
	{
		waitForClickable(CartBtn).click();
	}
	
	
	public void scrollFooter()
	{
		scrollToElement(footer);
	}
	
	public String subscriptionText()
	{
		return getElementText(Subscription);
	}
	
	public void enterEmail(String email)
	{
		SubscriptionEmailField.sendKeys(email);
	}
	
	public void clickBtnSubscription()
	{
		SubscriptionBtn.click();
	}
	
	 public String getSubscriptionSuccessMessage() {
	        return getElementText(SuccessfulMsg, "present");
	    }

}
