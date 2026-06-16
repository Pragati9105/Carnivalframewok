package UITesttingAutomation;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElementsbylink {
	
	
	public void Findallelements() {
		WebDriver driver= new ChromeDriver();
		driver.get("http://www.ajayautomates.com/");
		List<WebElement> links = driver.findElements(By.tagName("a")); //13
		
		System.out.println("Total links count is" +links.size());
		
		for(int i=0;i<links.size();i++)
		{
			String linktext=links.get(i).getText();
			System.out.println(linktext);
		}
		driver.quit();
		
	}
}
