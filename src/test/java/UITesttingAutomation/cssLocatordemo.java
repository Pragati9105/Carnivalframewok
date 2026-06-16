package UITesttingAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssLocatordemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		//tag id
		driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//tag classname attribute
		driver.findElement(By.cssSelector("input.input_error[placeholder=\"Password\"]")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("input#login-button")).click();
		

	}

}
