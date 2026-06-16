package uitests;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import java.util.HashMap;
import java.util.Map;

import Base.BaseTest;
import pageobjects.Loginpage;

@Listeners(listnerstest.TestListener.class)

public class Logintest extends BaseTest{

	Loginpage page;
	
	@BeforeClass
	public void pagesetup()
	{
		
		 page =new Loginpage(driver);
		 
	}
	
	@Test (priority=0,enabled=true)
	public void launchappandvalidatetitle() {
		
		String actualpagetitle =driver.getTitle(); // return swag labs
		String expectedpagetitle= "Swag Labs";
		Assert.assertEquals(actualpagetitle, expectedpagetitle);
		Assert.assertTrue(page.isusernamedisplayed());
		Assert.assertTrue(page.ispassworddisplayed());
		Assert.assertTrue(page.islogindisplayed());
	}
	
	@Test(priority=1,enabled=true)
	public void invalidLoginTest() throws InterruptedException {
	page.loginapplication("user-name", "wrong_pass");
	String error = page.geterrormessage();
	Assert.assertTrue(error.contains("Username and password do not match"));
	}
	
	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() throws InterruptedException {
		driver.navigate().refresh();
	    page.clickloginbutton();
	    Thread.sleep(1000);
	    String error = page.geterrormessage();
	    Assert.assertTrue(error.contains("Username is required"));
	}
	
	@Test(priority=3,enabled=true)
	public void lockedUserTest() throws InterruptedException {
		driver.navigate().refresh();	
		page.loginapplication("locked_out_user", "secret_sauce");
		String error = page.geterrormessage();
		Assert.assertTrue(error.contains("locked out"));
		log.info("locked out successfully");
	}
	
	@Test (priority=4,enabled=true)
	public void logintoapp() throws InterruptedException {
		driver.navigate().refresh();
		page.loginapplication("standard_user", "secret_sauce");
		String error = page.geterrormessage();
		
		// after login
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));
	}
	
	@Test(priority=5 ,enabled=true)
	public void logoutTest() {
	  page.logoutapplication();
	  Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
	}
	
	
}