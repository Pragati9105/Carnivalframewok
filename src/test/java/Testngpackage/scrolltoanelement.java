package Testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class scrolltoanelement {

WebDriver driver;
	
	@Test
	public void scrollintoviewTest() throws InterruptedException {	
		driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/");
		driver.manage().window().maximize();
		WebElement linkname= driver.findElement(By.xpath("//a[text()='Browser interactions']"));
		
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true);",linkname);
		Thread.sleep(5000);
		linkname.click();
		Thread.sleep(5000);
		driver.quit();
	}
	}

