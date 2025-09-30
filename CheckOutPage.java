package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class CheckOutPage {

	protected WebDriver driver;

	public CheckOutPage(WebDriver driver) throws InterruptedException {
		this.driver = driver;

	}

	public void CheckOut() throws InterruptedException {

		// Click Cart Icon
		driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[1]/div[3]/a")).click();
		// hard assertion
		String expectedURL = "https://www.saucedemo.com/cart.html";
		String currentUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedURL, currentUrl);
		System.out.println("Navigated to Cart-page successfully.");
		Thread.sleep(3000);

		// click checkout button

		driver.findElement(By.id("checkout")).click();
		// Hard assertion checkout page

		String expectedURL1 = "https://www.saucedemo.com/checkout-step-one.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(expectedURL1, currentURL);
		System.out.println("Navigated to Checkout page successfully.");
		Thread.sleep(3000);


		driver.findElement(By.id("first-name")).sendKeys("Meher");
		driver.findElement(By.id("last-name")).sendKeys("Afroz");
		driver.findElement(By.id("postal-code")).sendKeys("1216");

		Thread.sleep(4000);
		driver.findElement(By.id("continue")).click();
		Thread.sleep(5000);

		// Hard assertion checkout-Overview page
		String expectedUrl6 = "https://www.saucedemo.com/checkout-step-two.html";
		String actualUrl6 = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl6, expectedUrl6);
		System.out.println("Navigated to Checkout: Overview Page successfully.");
		Thread.sleep(3000);

		// click finish button
		driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div[9]/button[2]")).click();

		// Hard assertion checkout-complete page assertion
		String expectedUrl7 = "https://www.saucedemo.com/checkout-complete.html";
		String actualUrl7 = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl7, expectedUrl7);
		System.out.println("Checkout: Complete!  successfully.");
		Thread.sleep(3000);
		
		// get Thanks for order text
		WebElement thanksmsg = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/h2"));
		String Current = thanksmsg.getText();
		String ActualText = "Thank you for your order!";
		Assert.assertEquals(ActualText, Current );
		System.out.println("Order Complete");
	    Thread.sleep(3000);
	    
	 // click Back Home  button 
		driver.findElement(By.id("back-to-products")).click();
		Thread.sleep(3000);
		
		// ProductPage Hard Assertion getCurrenturl()
		String expectedUr8 = "https://www.saucedemo.com/inventory.html";
		String actualUr8 = driver.getCurrentUrl();
		Assert.assertEquals(actualUr8, expectedUr8);
		System.out.println("Back Home successfully.");
		Thread.sleep(2000);

	}

}
