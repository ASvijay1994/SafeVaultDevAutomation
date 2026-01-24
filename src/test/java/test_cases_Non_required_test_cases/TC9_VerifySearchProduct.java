package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.ProductPage;
import page_objects.SearchProductPage;
import test_base.BaseClass;

public class TC9_VerifySearchProduct extends BaseClass {
	
	@Test()
	public void verifySearchProduct() throws InterruptedException
	{
		ProductPage productPage = new ProductPage(driver);
		// 1. verify home page title
		Assert.assertTrue(productPage.isProductPageTitleCorrect("Automation Exercise"),
				"Home page Title Not Display");
		//2. verify product page title
		productPage.clickProductBtn();
		Assert.assertTrue(productPage.isProductPageTitleCorrect("Automation Exercise - All Products"), 
		        "All Product page Title Not Display");
		
		
		//3. enter search field and click Btn.
		SearchProductPage searchpage = new SearchProductPage(driver);
		searchpage.enterSearchField(p.getProperty("search"));
		searchpage.clickSearchBtn();
		
		//4. scroll the last product TShirt.
		searchpage.verifySearchHasAtLeastOneTshirt();
		
		
		
		
		
		
		
		
		
	}
	
	
	
}
