package UserAuthentication;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenActivity {
	static WebDriver driver;

	public static WebDriver getDriver() {
		return driver = new ChromeDriver();
	}

	public static String takeScreenShot() {
		try {
			File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			DateFormat format = new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
			String fileName = format.format(new Date());
			File destination = new File("src\\test\\java\\UserAuthentication\\img" + fileName + ".png");
			FileUtils.copyFile(file, destination);
			Thread.sleep(3000);
			return "Success";
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return "failure";
	}
	

	public static void clickSearchBus() {
		try {
			driver.findElement(By.xpath("//div[@id='corover-close-btn']")).click();
			driver.manage().window().maximize();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 500);");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//div[@id='submitSearch']")).click();
			Thread.sleep(1000);
			if((driver.switchTo().alert().getText()).matches("Please select start place.")) {
				driver.switchTo().alert().accept();
			}else {
				driver.switchTo().alert().dismiss();
				ScreenActivity.takeScreenShot();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public static void main(String[] args) {
		try {
			driver = ScreenActivity.getDriver();
			driver.get("https://ksrtc.in");
			ScreenActivity.takeScreenShot();
			ScreenActivity.clickSearchBus();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
