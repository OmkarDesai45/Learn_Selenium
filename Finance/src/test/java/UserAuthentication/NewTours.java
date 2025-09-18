package UserAuthentication;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewTours {

	static WebDriver driver;
	
	public static WebDriver setup() {
		return driver = new ChromeDriver();
	}
	
	public static void main(String[] args) {
		driver = NewTours.setup();
		driver.get("https://demo.guru99.com/test/newtours/index.php");
		
		try {
			WebElement username = driver.findElement(By.name("userName"));
			username.sendKeys("mercury");
			
			WebElement password = driver.findElement(By.name("password"));
			password.sendKeys("mercury");
			
			driver.findElement(By.name("submit")).click();
			
			driver.findElement(By.linkText("Flights")).click();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
