package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.CheckoutPage;
import page_objects.HomePage;
import test_base.BaseClass;

public class TC11_VerifySubscriptionInCart  extends BaseClass{
	
	@Test
	public void verifySubscribtionInCart()
	{
		HomePage homePage = new HomePage(driver);
		// 1. Verify that home page is visible successfully
		Assert.assertEquals(homePage.getPageTitle(), "Automation Exercise", "Title not match");
		CheckoutPage chackeoutPage = new CheckoutPage(driver);
		chackeoutPage.clickCartBtn();
		chackeoutPage.scrollFooter();
		chackeoutPage.enterEmail(p.getProperty("email"));
		chackeoutPage.clickBtnSubscription();
		chackeoutPage.getSubscriptionSuccessMessage();
		
		
	}
	

}
