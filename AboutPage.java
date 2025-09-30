package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


public class AboutPage {
  
	protected WebDriver driver;

	public AboutPage(WebDriver driver) throws InterruptedException {
		this.driver = driver;
	}
	
	public void About() throws InterruptedException {

		String ExpectedURL = "https://www.saucedemo.com/inventory.html";
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, currentURL);
		System.out.println("Navigated to Inventory Page successfully.");
		Thread.sleep(5000);
		
		//Click menu
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(2000);
		
		//Click Logout from sidebar
		driver.findElement(By.id("about_sidebar_link")).click();
	
	
	//Check user navigated to login page or not
	String expectedurl="https://saucelabs.com/";
	String currenturl= driver.getCurrentUrl();
	Assert.assertEquals(expectedurl,currenturl);
	System.out.println("user is redirected to the about page.");
	Thread.sleep(2000);	
	
	//verify banner text
	WebElement banner=driver.findElement(By.xpath("/html/body/div[1]/div[4]/div/div/div[1]/div/div[1]/div[1]/h1"));
	String CurrentText=banner.getText();
	String ExpecteText="Build apps users love with AI-driven quality";
	Assert.assertEquals(ExpecteText,CurrentText, "Text Mismatch");
//	System.out.println("Invalid Credential");

	}
	
}
