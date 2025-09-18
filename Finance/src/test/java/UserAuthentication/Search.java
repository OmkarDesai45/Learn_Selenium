package UserAuthentication;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Search {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void main(String[] args) {

		driver = Search.getDriver();
		driver.get("https://amazon.in/");
		try {
			WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
			searchBox.sendKeys("iphone 16 pro max", Keys.ENTER);

			driver.findElement(By.id("a-autoid-1-announce")).click();

			// *********************************************************
			searchBox = driver.findElement(By.id("twotabsearchtextbox"));

			searchBox.clear();

			searchBox.sendKeys("iphone 16", Keys.ENTER);

			driver.findElement(By.id("a-autoid-1-announce")).click();

			driver.findElement(By.id("nav-cart-text-container")).click();

			driver.findElement(By.xpath("//button[2][@class='a-declarative']")).click();

			List<WebElement> productList = driver
					.findElements(By.xpath("//ul//li[@class = 'sc-item-product-title-cont']/span//h4/span/span[2]"));

			for (WebElement product : productList) {
				if ((product.getText()).contains("iPhone 16 128 GB: 5G Mobile Phone with Camera Control")) {
					System.out.println("True");
				} else {
					System.out.println("False");
				}
				System.out.println(product.getText());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
