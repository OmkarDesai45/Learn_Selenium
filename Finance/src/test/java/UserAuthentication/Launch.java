package UserAuthentication;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {

	static WebDriver driver;

	// WebDriver driver1;
	public static WebDriver setup() {
		// open browser
		return driver = new ChromeDriver();
		// driver1 = new FirefoxDriver();
	}

	public static void main(String[] args) {
		driver = Launch.setup();
		driver.get("https://www.facebook.com");
//		String mainWindowId = driver.getWindowHandle();
		// launch.driver1.get("https://www.amazon.com");
		try {
			// username
//			WebElement username = launch.driver.findElement(By.id("email"));
//			username.sendKeys("u1@gmail.com");
//
//			// password
//			WebElement password = launch.driver.findElement(By.id("pass"));
//			password.sendKeys("test");

			// log
//			launch.driver.findElement(By.name("login")).click();
//			launch.driver.findElement(By.linkText("Forgotten password?")).click();
			
			driver.findElement(By.linkText("Create new account")).click();
			
			WebElement firstname = driver.findElement(By.name("firstname"));
			firstname.sendKeys("Karan");
			WebElement surname = driver.findElement(By.name("lastname"));
			surname.sendKeys("Nagpal");
			WebElement dayob = driver.findElement(By.name("birthday_day"));
			dayob.sendKeys("21");
			WebElement monthob = driver.findElement(By.name("birthday_month"));
			monthob.sendKeys("12");
			WebElement yearob = driver.findElement(By.name("birthday_year"));
			yearob.sendKeys("1999");
			WebElement mobileNumber = driver.findElement(By.name("reg_email__"));
			mobileNumber.sendKeys("workonit45@gmail.com");
			WebElement password = driver.findElement(By.name("reg_passwd__"));
			password.sendKeys("welcome");			
			WebElement gender = driver.findElement(By.xpath("//input[@name = 'sex' and @value = '2']"));
			if(!gender.isSelected()) {
				gender.click();
			}
			Set<String> allWindow = driver.getWindowHandles();
			System.out.println("Window no:"+allWindow.size());
			
			for(String win:allWindow) {
				driver.switchTo().window(win);
				String currentUrl = driver.getCurrentUrl();
				String title = driver.getTitle();
				System.out.println(currentUrl+" ******** "+title);
			}

			driver.findElement(By.name("websubmit")).click();
			
			//only driver gets terminated.
			//driver.close();
			
			//It closes all the opened screens along with driver. Best practice to use is quit().
			//driver.quit();	
			} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
