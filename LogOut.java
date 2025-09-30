package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LogOut {

	protected WebDriver driver;

	public LogOut(WebDriver driver) throws InterruptedException {
		this.driver = driver;
	}

	public void CheckLogOut() throws InterruptedException {

		String ExpectedURL = "https://www.saucedemo.com/inventory.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, currentURL);
		System.out.println("Product Page URL assertion complete successfully.");
		Thread.sleep(5000);
		
		//Click menu
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(2000);
		
		//Click Logout from sidebar
		driver.findElement(By.id("logout_sidebar_link")).click();
	
	
	//Check user navigated to login page or not
	String expectedurl="https://www.saucedemo.com/";
	String currenturl= driver.getCurrentUrl();
	Assert.assertEquals(expectedurl,currenturl);
	System.out.println("user is redirected to the login page.");
	Thread.sleep(2000);	
	
	}
	
}