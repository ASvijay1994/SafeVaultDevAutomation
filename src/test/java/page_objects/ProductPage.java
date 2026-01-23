package page_objects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPage extends BasePage {
	
	public ProductPage (WebDriver driver) {
		super(driver);
	}
	// locators
	@FindBy(xpath="//a[contains(text(), 'Products')]")
	public WebElement productBtn;
	@FindBy(xpath="//div[@class='productinfo text-center']")
	public List<WebElement> allProducts;
	@FindBy(xpath = "(//a[contains(text(),'View Product')])[1]")
	public WebElement firstViewProductBtn;
	
	//methods
	public boolean isProductPageTitleCorrect(String expectedTitle)
	{
		return getPageTitle().equals(expectedTitle);
	}
	public void clickProductBtn()
	{
		waitForClickable(productBtn).click();;
	}
	public int getProductCount()
	{
		return allProducts.size();
	}
	public void scrollToLastProduct() {
	    if (!allProducts.isEmpty()) {
	        scrollToElement(allProducts.get(allProducts.size() - 1)); // use BasePage method
	    }
	}
	public ProductDetailPage clickViewProduct() {
	        scrollToElement(firstViewProductBtn);
	        waitForClickable(firstViewProductBtn).click();
	        return new ProductDetailPage(driver);   // navigate to next page
	    }
}

	
	
	
	
	
	
	

