package UserAuthentication;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook {

	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static void customClick() {
		driver.findElement(By.xpath("//label[text()='Custom']")).click();
	}

	public static void maleClick() {
		driver.findElement(By.xpath("//label[text()='Male']")).click();
	}

	public static void femaleClick() {
		driver.findElement(By.xpath("//label[text()='Female']")).click();
	}

	public static void allRadioClick() {
		List<WebElement> list = driver.findElements(By.xpath("//label[@class='_58mt']"));
		try {
			//By Enhanced for loop
//			for(WebElement element : list) {
//				System.out.println(element);
//				element.click();
//				Thread.sleep(2000);
//			}
			
			//By Normal for loop select only male and break
			for (int i = 0; i < list.size(); i++) {
				System.out.println(list.get(i).getText());
				if(list.get(i).getText().equals("Male")) {
					list.get(i).click();
					Thread.sleep(2000);
					break;
				}
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void dayTest() {
		try {
			WebElement day = driver.findElement(By.xpath("//select[@id='day']"));
			Select select = new Select(day);
			select.selectByIndex(0);
			Thread.sleep(2000);
			select.selectByValue("5");
			Thread.sleep(2000);
			select.selectByVisibleText("10");
			Thread.sleep(2000);
			select.selectByContainsVisibleText("7");
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void monthTest() {
		try {
			WebElement month = driver.findElement(By.xpath("//select[@id='month']"));
			Select select = new Select(month);
			select.selectByIndex(0);
			Thread.sleep(2000);
			select.selectByValue("5");
			Thread.sleep(2000);
			select.selectByVisibleText("Jun");
			Thread.sleep(2000);
			select.selectByContainsVisibleText("Ma");
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void yearTest() {
		try {
			WebElement year = driver.findElement(By.xpath("//select[@id='year']"));
			Select select = new Select(year);
//			select.selectByIndex(0);
//			Thread.sleep(2000);
//			select.selectByValue("2020");
//			Thread.sleep(2000);
//			select.selectByVisibleText("1905");
//			Thread.sleep(2000);
//			select.selectByContainsVisibleText("20");
//			Thread.sleep(2000);
			List<WebElement> list = select.getOptions();
			for(WebElement element:list) {
				String temp = element.getText();
				select.selectByVisibleText(temp);
				Thread.sleep(100);
			}
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {

		driver = Facebook.getDriver();
		driver.get("https://facebook.com");
		try {
			driver.findElement(By.linkText("Create new account")).click();

//			Facebook.customClick();
//			Thread.sleep(2000);
//			
//			Facebook.maleClick();
//			Thread.sleep(2000);
//			
//			Facebook.femaleClick();

//			Facebook.allRadioClick();
			
//			Facebook.dayTest();
			
//			Facebook.monthTest();
			
			Facebook.yearTest();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}

}
