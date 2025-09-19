package com.SeleniumTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import UserAuthentication.ScreenActivity;

public class Registration {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void maleClick() {
		driver.findElement(By.xpath("//input[@name='Gender' and @value='M']")).click();
	}

	public static void femaleClick() {
		driver.findElement(By.xpath("//input[@name='Gender' and @value='F']")).click();
	}

	public static void registration() {
		try {
			driver.manage().window().maximize();
			// Click on register link
			driver.findElement(By.linkText("Register")).click();
			
			Registration.maleClick();

			WebElement firstName = driver.findElement(By.id("FirstName"));
			firstName.sendKeys("Samaj");

			WebElement lastName = driver.findElement(By.id("LastName"));
			lastName.sendKeys("Parivartan");

			WebElement email = driver.findElement(By.id("Email"));
			email.sendKeys("bxvywvhvasv@gmail.com");

			WebElement password1 = driver.findElement(By.id("Password"));
			password1.sendKeys("123456789");

			WebElement password2 = driver.findElement(By.id("ConfirmPassword"));
			password2.sendKeys("123456789");

			driver.findElement(By.id("register-button")).click();
			String msg = ScreenActivity.takeScreenShot();
			System.out.println("Message = "+msg);
			Thread.sleep(2000);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			//driver.quit();
		}
	}

	public static void main(String[] args) {
		driver = Registration.getDriver();
		driver.get("https://demowebshop.tricentis.com/");

		Registration.registration();
	}

}
