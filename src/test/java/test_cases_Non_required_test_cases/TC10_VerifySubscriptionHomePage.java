package test_cases_Non_required_test_cases;

import org.testng.Assert;
import org.testng.annotations.Test;

import page_objects.HomePage;
import test_base.BaseClass;

public class TC10_VerifySubscriptionHomePage  extends BaseClass{
	
	@Test()
	public void verifySubscriptionHomePage()
	{
		HomePage homePage = new HomePage(driver);
		// 1. Verify that home page is visible successfully
		Assert.assertEquals(homePage.getPageTitle(), "Automation Exercise", "Title not match");
		// 2. Scroll down to footer
		homePage.scrollFooter();
		//3. Verify text 'SUBSCRIPTION'
		Assert.assertEquals(homePage.getSubscriptionText(),p.getProperty("subscriptionText"), 
				"text not match");
		//4. Enter email address 
		homePage.enterEmail(p.getProperty("email"));
		//5. input and click arrow button
		homePage.clickSubscribeBtn();
		//6. Verify success message 'You have been successfully subscribed!' is visible
		Assert.assertEquals(homePage.getSubscriptionSuccessMessage(),p.getProperty("successfulSubscriptionMsg"), 
				"Subscription success message not displayed");
		
	}
	
	

}
