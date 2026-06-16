package uitests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class Launchapptest {
	
	WebDriver driver;
	@BeforeClass
	public void BrowserSetUp() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
	}

	@Test  (priority=0, enabled =true)
	public void LoginLaunchappandValidateTitle() {		
    //launch a browser
	//Enter url //click enter	
		
		
		String pagetitle = driver.getTitle();
		String expectedtitle = "https://www.saucedemo.com/";
		Assert.assertEquals(pagetitle, expectedtitle);
	}
	
		@Test
		public void Login() {		
	    //launch a browser
		//Enter url //click enter	
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			
			WebElement username = driver.findElement(By.id("user-name"));
			username.sendKeys("standard_user");
			
			WebElement password = driver.findElement(By.id("password"));
			password.sendKeys("secret_sauce");
			
			WebElement loginbtn = driver.findElement(By.name("login-button"));
			loginbtn.click();
			
			
				
			
		}
		
		@AfterClass
		public void TearDown() {
			driver.quit();
		}
	}

