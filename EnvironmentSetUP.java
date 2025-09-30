package EnvironmentSetup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnvironmentSetUP {
 
	protected WebDriver driver;
	
	public void setup() {
		
		//lunch chrome browser
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Setup Complete");
		
		//use wait for all and set url of the browser
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.saucedemo.com/");
	}
	
	public void closeDown() {
		if(driver!= null) {
			driver.quit();
		}
	}
	
	public WebDriver getDriver() {
		return driver;
	}
}
