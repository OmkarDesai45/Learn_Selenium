package com.Desktop;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DesktopLogin {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}
	
	public static void login() {
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		try {
			Thread.sleep(1000);
			
			WebElement email = driver.findElement(By.xpath("//input[@id='Email']"));
			email.sendKeys("jgsBDJBbkbd@gmail.com");
			
			Thread.sleep(1000);
			
			WebElement password = driver.findElement(By.xpath("//input[@id='Password']"));
			password.sendKeys("123456789");
			
			Thread.sleep(1000);
			
			WebElement login = driver.findElement(By.xpath("//input[@value='Log in']"));
			login.click();
			
			Thread.sleep(2000);
//			DesktopLogin.addToCart();
			System.out.println("Logged in successfully");
			
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();}
		}
		
		public static void addToCart() {
			try {
				WebElement addToCart = driver.findElement(By.xpath("//li/a/href[@href='/computers']"));
				addToCart.click();
				Thread.sleep(1000);
				
				WebElement addDesktop = driver.findElement(By.xpath("//li[@class='active']//a[normalize-space()='Desktops']"));
				addDesktop.click();
				Thread.sleep(1000);
				
				WebElement addDesktopToCart = driver.findElement(By.xpath("/html[1]/body[1]/div[4]/div[1]/div[4]/div[2]/div[2]/div[2]/div[3]/div[1]/div[1]/div[2]/div[3]/div[2]/input[1]"));
				addDesktopToCart.click();
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
		}
		
		public static void verifyProduct() {
			try {
				Thread.sleep(1000);
				driver.findElement(By.linkText("Shopping cart")).click();
				Thread.sleep(1000);

				List<WebElement> list = driver.findElements(By.xpath("//tr[@class='cart-item-row']"));
				for (WebElement element : list) {
					if (element.getText().contains("14.1-inch Laptop")) {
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
		driver = DesktopLogin.getDriver();
		
		//Opening website
		driver.get("https://demowebshop.tricentis.com/");
		
		//logging with registered Credentials
		DesktopLogin.login();
		
		//Adding product to cart
		DesktopLogin.addToCart();
		
		//Verifying the product is added successfully
		DesktopLogin.verifyProduct();
	}

}