package page_objects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class SearchProductPage extends BasePage {
	
    // constructor
    public SearchProductPage(WebDriver driver) {
        super(driver);
    }
	
    // locators
    @FindBy(id = "search_product")
    private WebElement searchField;
	
    @FindBy(id = "submit_search")
    private WebElement searchBtn;
	
    @FindBy(xpath = "//p[contains(text(),'Tshirt') or contains(text(),'T-Shirt') or contains(text(),'T SHIRT')]")
    private List<WebElement> tshirtText;
	
    // methods
    public void enterSearchField(String name) {
        searchField.sendKeys(name);
    }
	
    public void clickSearchBtn() {
        searchBtn.click();
    }
	
    public void verifySearchHasAtLeastOneTshirt() {
        boolean found = false;

        for (WebElement product : tshirtText) {
            String name = product.getText().toLowerCase();
            System.out.println("🔍 Found product: " + name);

            if (name.contains("tshirt") || name.contains("t-shirt") || name.contains("t shirt")) {
                found = true;
                break;
            }
        }

        Assert.assertTrue(found, "❌ No product contains 'Tshirt'");
    }


}
