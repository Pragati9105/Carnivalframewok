package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

	WebDriver driver;
	
	By username = By.id("user-name");
	By password = By.id("password");
	By loginbutton = By.id("login-button");
	By errormessage = By.cssSelector("h3");
	By menubutton = By.id("react-burger-menu-btn");
	By Loginnutton = By.id("logout_sidebar_link");
	
	public Loginpage(WebDriver driver) {
		this.driver= driver;
		
	}
	
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
		
	}
	public void enterpassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
		
	}
	
	public void clickloginbutton() throws InterruptedException {
		driver.findElement(loginbutton).sendKeys();
		Thread.sleep(1000);
		
	}
	
	public void loginapplication(String user, String pwd) throws InterruptedException {
		enterusername(user);
		enterpassword(pwd);
		clickloginbutton();
	}
	public void logoutapplication() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  
		    // Step 1: Click menu button
		    driver.findElement(By.id("react-burger-menu-btn")).click();

		    // Step 2: Wait until logout is visible
	// Step 2: Wait until logout is visible
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));

		    // Step 3: Click logout
		    driver.findElement(By.id("logout_sidebar_link")).click();

		    // Step 4: Validate
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
		    
	}
	public String geterrormessage() {
		return driver.findElement(errormessage).getText();
	}
	public boolean isusernamedisplayed() {
		return driver.findElement(username).isDisplayed();
		
	}
	public boolean ispassworddisplayed() {
		return driver.findElement(password).isDisplayed();
		
	}
	public boolean islogindisplayed() {
		return driver.findElement(loginbutton).isDisplayed();
		
	}
	
}
