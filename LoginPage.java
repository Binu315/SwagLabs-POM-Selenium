package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


public class LoginPage {
  
	protected WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		
		// User hard assertion
		WebElement text = driver.findElement(By.xpath("/html/body/div/div/div[1]"));
		String CurrentText = text.getText();
		String ExpectedText = "Swag Labs";
		Assert.assertEquals(CurrentText, ExpectedText, "Condition Mismatch");
		System.out.println("we are in Login Page");
	}
	
	
	public void enterUser(String username) {
		driver.findElement(By.id("user-name")).sendKeys(username);
		System.out.println("Username set Completed");
	
	}
	
	public void enterPassword(String password) {
		driver.findElement(By.id("password")).sendKeys(password);
		System.out.println("Username set Completed");
	
	}
	
	public void clickLogin() {
		driver.findElement(By.id("login-button")).click();
	}
	
	public void login(String username, String password) {
        enterUser(username);
        enterPassword(password);
        clickLogin();             
}
	
	
  }

