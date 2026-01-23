package page_objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Search extends BasePage {
	
	public Search(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css="#logo > h1 > a")
	WebElement clickOnHomepAge;
	
	
	@FindBy(xpath="//input[@name='search']")
	WebElement searchTextField;
	
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
	WebElement clickHomePageSearchButton;
	
	@FindBy(xpath="//*[@id=\\\"content\\\"]/div[3]/div/div/div[2]/div[2]/button[3]/i")
	WebElement compareProduct;
	
	
	
	@FindBy (xpath="\r\n"
			+ "//div[@class='caption']//a[contains(text(),'iMac')]")
	WebElement iMacText;
	
	@FindBy (xpath="\r\n"
			+ "//p[contains(text(),'There is no product that matches the search criter')]")
	WebElement FtbitText;
	
	@FindBy (xpath="\r\n"
			+ "//p[contains(text(),'There is no product that matches the search criter')]")
	WebElement noText;
	
	@FindBy (xpath="\r\n"
			+ "//label[normalize-space()='Search in product descriptions']")
	WebElement selectField;
	
	@FindBy (xpath="//input[@placeholder='Search']")
	WebElement SearchPageSearchField;
	
	@FindBy (xpath="//input[@id='button-search']")
	WebElement clickSearchPagebutton;
	
	@FindBy (xpath="//h1[contains(text(),'Search - iMac Product:')]")
	WebElement iMacDescription;
	
	@FindBy (xpath="//select[@name='category_id']")
	WebElement clickCategoryDropdown;
	
	@FindBy (xpath="//*[@id=\"content\"]/div/div[2]/select/option[3]")
	WebElement selectCategory;
	
	@FindBy (css="//*[@id=\"content\"]/div/div[2]/select/option[3]")
	WebElement pcSelectDropDown;
	
	@FindBy (xpath="//p[contains(text(),'There is no product that matches the search criter')]")
	WebElement noProductMatches;
	
	//iMac Page validate
	
	@FindBy (xpath="//button[@id='list-view']")
	WebElement listButtoniMac;
	
	@FindBy (xpath="//div[@class='product-layout product-list col-xs-12']//button[1]")
	WebElement clickOnAddToCartButton;
	
	@FindBy (xpath="//div[@class='alert alert-success alert-dismissible']")
	WebElement addImacShoppingCart;
	
	@FindBy (xpath="//div[@class='product-layout product-list col-xs-12']//button[2]")
	WebElement clickOnAddToWishList;
	
	@FindBy (xpath="//button[3]")
	WebElement compareThisProduct;
	
	
	public void homePageClick ()
	{
		clickOnHomepAge.click();
	}
	
	public void Searchfunctionality(String search)
	{
		searchTextField.sendKeys(search);
	}
	
	public void clickHomePageSearchButton() {
		clickHomePageSearchButton.click();
	}
	
	
	
	public String iMacTextDisplay () {
		
		return(iMacText.getText());
		
	}
	
   public String iMacProductDesription () {
		
		return(iMacDescription.getText());
		
	}
	
    public String FtbitTextDisplay () {
		
		return(FtbitText.getText());
		
	}
    
 public String NoDisplay () {
		
		return(noText.getText());
		
	}
 
 public void SearchPageSearchField (String search) {
		
	 SearchPageSearchField.sendKeys(search);
		
	}
 
 public void clickSearchPagebutton () {
		
	 clickSearchPagebutton.click();
		
	}
 
 
 
 public void Selectbutton () {
		
		selectField.click();
		
	}
 
 public void clickAllCategoryDropDown() {
	 
	 clickCategoryDropdown.click();
	 
 }
 
 public void selectCategory()
 {
	 selectCategory.click();
 }
 
 public void selectPc()
 {
	 pcSelectDropDown.click();
 }
 
 public String productMsgDisplay()
 {
	 return(noProductMatches.getText());
 }
 
 // validate iMac page 
 
 public void clickListButton()
 {
	 listButtoniMac.click();
 }
	
	
 public void clickOnAddToCartButton()
 {
	 clickOnAddToCartButton.click();
 }
 
 public String addImacShoppingCart()
 {
	 return (addImacShoppingCart.getText());
 }
 
 //clickOnAddToWishList
 
 public void clickOnAddToWishList()
 {
	 clickOnAddToWishList.click();
 }
 
 public void clickCompareThisProduct()
 {
	 compareThisProduct.click();
 }
 
 
	
}


