package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.ProductDetailPage;
import page_objects.ProductPage;
import test_base.BaseClass;

public class TC8_VerifyAllProductAndDetail extends BaseClass {
	@Test()
	public void verifyProductAndProductInfo() throws InterruptedException
	{
		ProductPage productPage = new ProductPage(driver);
		// 1. verify home page title
		Assert.assertTrue(productPage.isProductPageTitleCorrect("Automation Exercise"),
				"Home page Title Not Display");
		//2. click product button
		productPage.clickProductBtn();
		//3. verify product page title
		Assert.assertTrue(productPage.isProductPageTitleCorrect("Automation Exercise - All Products"), 
        "All Product page Title Not Display");
		// 4. Scroll down gradually (example: 3 times)
		for (int i=0; i<3;i++)
		{
			productPage.scrollBy(0, 1200);   // scroll 500px down
	        Thread.sleep(1000);            // wait for page to adjust
		}
		 // Step 5: Click first product and land on detail page
	    ProductDetailPage detailPage = productPage.clickViewProduct();
        // Step 6: Verify product details
	    Assert.assertTrue(detailPage.isProductNameVisible(), "Product name is missing");
	    Assert.assertTrue(detailPage.isCategoryVisible(), "Product category is missing");
	    Assert.assertTrue(detailPage.isPriceVisible(), "Product price is missing");
	    Assert.assertTrue(detailPage.isAvailabilityVisible(), "Availability is missing");
	    Assert.assertTrue(detailPage.isConditionVisible(), "Condition is missing");
	    Assert.assertTrue(detailPage.isBrandVisible(), "Brand is missing");
	}
	}


