package UserAuthentication;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowChange {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void main(String[] args) {
		driver = WindowChange.getDriver();
		driver.get("https://facebook.com");
		try {
			driver.findElement(By.linkText("Create new account")).click();
			String mainId = driver.getWindowHandle();

			driver.findElement(By.linkText("Privacy Policy")).click();

			Set<String> windows = driver.getWindowHandles();
			for (String win : windows) {
				if (win.equals(mainId)) {
					System.out.println("*********Parent*********");
					driver.switchTo().window(win);
					String currentUrl = driver.getCurrentUrl();
					String title = driver.getTitle();
					System.out.println(currentUrl + " ******** " + title);
				} else {
					System.out.println("*******Child***********");
					driver.switchTo().window(win);
					driver.findElement(By.linkText("Meta Products")).click();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
