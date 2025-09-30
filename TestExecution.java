package Executions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import EnvironmentSetup.EnvironmentSetUP;
import Pages.AboutPage;
import Pages.CheckOutPage;
import Pages.LogOut;
import Pages.LoginPage;
import Pages.ProductPage;

public class TestExecution extends EnvironmentSetUP {

	private LoginPage loginPage;
	private ProductPage productPage;
	private CheckOutPage checkoutPage;
	private LogOut logout;
	private AboutPage about;

	@BeforeMethod
	public void setupTest() throws InterruptedException {
		setup();
		loginPage = new LoginPage(getDriver());
		productPage = new ProductPage(getDriver());
		checkoutPage = new CheckOutPage(getDriver());
		logout = new LogOut(getDriver());
		about = new AboutPage(getDriver());
	}

	@Test(priority = 1)
	public void login() throws InterruptedException {
		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();

		// User hard assertion
		String ExpectedURL = "https://www.saucedemo.com/inventory.html";
		String CurrentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, CurrentURL, "Condition Mismatch");
		System.out.println("Login completed successfully");

		Thread.sleep(4000);

	}

	@Test(priority = 2)
	public void loginWithIvalidCredential() throws InterruptedException {
		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret");
		loginPage.clickLogin();

		// User hard assertion
		WebElement error = driver.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/div[3]/h3"));
		String errormsg = error.getText();
		String Expectedmsg = "Epic sadface: Username and password do not match any user in this service";
		Assert.assertEquals(Expectedmsg, errormsg, "Condition Mismatch");
		System.out.println("Invalid Credential");

		Thread.sleep(4000);

	}

	@Test(priority = 3)

	public void ProductPage() throws InterruptedException {
		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();
		Thread.sleep(4000);

		productPage.HighToLow();
		Thread.sleep(4000);
		productPage.BuyFirstProduct();
		productPage.BuySecondProduct();

	}

	@Test(priority = 4)

	public void CheckOutPage() throws InterruptedException {

		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();
        Thread.sleep(3000);
        
		productPage.BuyFirstProduct();
		checkoutPage.CheckOut();
	}
	
	@Test(priority = 5)
	public void AboutPage() throws InterruptedException {
		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();

		about.About();
	}

	

	@Test(priority = 6)
	public void LogOutPage() throws InterruptedException {
		loginPage.enterUser("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();
		logout.CheckLogOut();

	}

	
	@AfterMethod
	public void CloseBrowser() {
		closeDown();
	}

}
