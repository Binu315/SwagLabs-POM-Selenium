package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductPage {

	protected WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver = driver;

	}

	public void HighToLow() {

		WebElement dropdown = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select"));
		Select select = new Select(dropdown);
		select.selectByIndex(3);
		System.out.println("Dropdown complete");

	}

	public void BuyFirstProduct() {

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-fleece-jacket"))).click();
		System.out.println(" Fist item add to cart clicked");

	}

	public void BuySecondProduct() throws InterruptedException {

		new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();
		System.out.println("Second item add to cart clicked");

		// click cart icon
		driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[1]/div[3]/a")).click();

		
		String expectedUrl = "https://www.saucedemo.com/cart.html";
		String getUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, getUrl);
		System.out.println("Cart-page URL assertion completed successfully.");

		// remove an item
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();
		Thread.sleep(2000);
		
		//Find the cart badge element
		WebElement cartBadge = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[1]/div[3]/a/span"));
		//  Get the number from cart badge
		String itemCount = cartBadge.getText();
		//  Print the number
		System.out.println("Number of products in cart: " + itemCount);
		Thread.sleep(3000);

//		// click continue shopping button
//		driver.findElement(By.id("continue-shopping")).click();
//
//		// back to product page hard assertion 
//		String expectedUrl2 = "https://www.saucedemo.com/inventory.html";
//		String actualUrl2 = driver.getCurrentUrl();
//		Assert.assertEquals(actualUrl2, expectedUrl2);
//		System.out.println("URL assertion completed successfully.");
//		Thread.sleep(2000);
		
		
		

		Thread.sleep(3000);

	}

}
