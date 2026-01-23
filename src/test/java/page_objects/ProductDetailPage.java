package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

public ProductDetailPage (WebDriver driver) {
		super(driver);
	}
//locators 
@FindBy(xpath = "//div[@class='product-information']//h2")
private WebElement productName;
@FindBy(xpath = "//div[@class='product-information']//p[contains(text(),'Category')]")
private WebElement category;
@FindBy(xpath = "//div[@class='product-information']//span")
private WebElement price;
@FindBy(xpath = "//div[@class='product-information']//b[text()='Availability:']/..")
private WebElement availability;
@FindBy(xpath = "//div[@class='product-information']//b[text()='Condition:']/..")
private WebElement condition;
@FindBy(xpath = "//div[@class='product-information']//b[text()='Brand:']/..")
private WebElement brand;

// methods
public boolean isProductNameVisible() 
{
	return productName.isDisplayed();
}
public boolean isCategoryVisible() 
{
	return category.isDisplayed(); 
}
public boolean isPriceVisible() {
	return price.isDisplayed();
	}
public boolean isAvailabilityVisible() { 
	return availability.isDisplayed(); 
	}

public boolean isConditionVisible() { 
	return condition.isDisplayed(); 
	}

public boolean isBrandVisible() 
{
	return brand.isDisplayed(); 
}














	
	
}
