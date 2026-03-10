package test_cases_Non_required_test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseLoginFunctionality {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
     driver.get("https://www.amazon.in/");
  
    driver.manage().window().maximize();
     driver.findElement(By.xpath("(//button[@class='nav-flyout-button nav-icon nav-arrow'])[2]")).click();
     driver.findElement(By.xpath("//span[@class='nav-action-inner']")).click();
		
		driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("8788092249");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@id='continue']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='ap_password']")).sendKeys("Vijay@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='signInSubmit']")).click();
	}

}
