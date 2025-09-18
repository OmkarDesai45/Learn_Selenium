package com.SeleniumTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCart {

	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void SearchProduct() {
		try {
			driver.manage().window().maximize();
			WebElement search = driver.findElement(By.id("small-searchterms"));
			search.sendKeys("laptop", Keys.ENTER);
			Thread.sleep(1000);
			AddToCart.addToCart();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void addToCart() {
		try {
			driver.findElement(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']")).click();
			Thread.sleep(1000);
			AddToCart.verifyProduct();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void verifyProduct() {
		try {
			driver.findElement(By.linkText("Shopping cart")).click();

			List<WebElement> list = driver.findElements(By.xpath("//tr[@class='cart-item-row']"));
			for (WebElement element : list) {
				if (element.getText().contains("14.1-inch Laptop 1590.00 1590.00")) {
					System.out.println("Product added Successfully");
				} else {
					System.out.println("Product not found");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}

	public static void main(String[] args) {
		// Search product
		driver = Registration.getDriver();
		driver.get("https://demowebshop.tricentis.com/");

		AddToCart.SearchProduct();

	}

}
