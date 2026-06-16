package Testngpackage;

import org.openqa.selenium.Alert;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Alerttest {
WebDriver driver;
	
	@Test
	public void dropdownvalidation() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		//WebElement alertbtn = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
		Alert alert=driver.switchTo().alert();
		//okbutton
		alert.accept();
		//cancelbutton
		alert.dismiss();
		driver.quit();
		
}

}
