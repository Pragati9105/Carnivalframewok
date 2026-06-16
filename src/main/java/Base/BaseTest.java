package Base;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    public WebDriver driver;
    
    public static Logger log = LogManager.getLogger(BaseTest.class);
    
    @BeforeClass
    public void browserSetup() {
        ChromeOptions options = new ChromeOptions();
        // Disable password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        // Chrome options
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-infobars");
        // Launch browser
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        log.info("Window maximized successfully");
        // Launch application
        driver.get("https://www.saucedemo.com/"); 
        log.info("Launched app successfully");
    }  
    
    public WebDriver getDriver() {
    	return driver;
    }
    
    public String captureScreenshot(String testName) {
    	String path = System.getProperty("user.dir")+ "/screenshots/" + testName + ".png";
    	try {
    	File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);	
    	File dest = new File(path);
    	FileUtils.copyFile(src, dest);
    	}catch (IOException e)
    	{
    		e.printStackTrace();
    	}
    	return path;
    }
    
    @AfterClass
    public void tearDown() {
        driver.quit();
        log.info("Browser session closed");
    }
}