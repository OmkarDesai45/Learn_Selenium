package UserAuthentication;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void main(String[] args) {
		driver = Amazon.getDriver();
		driver.get("https://amazon.in/");

		List<WebElement> list = driver.findElements(By.tagName("button"));
		System.out.println("Button count = "+list.size());
//		for (int i = 0; i < list.size(); i++) {
//			String text = list.get(i).getText();
//			System.out.println(text);
//		}
		int cnt=0;
		for(WebElement btn:list) {
			System.out.println(btn.getText());
			cnt++;
		}
		System.out.println("Button = "+cnt);
	}

}
