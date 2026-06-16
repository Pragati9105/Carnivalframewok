package Testngpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;

public class MultiselectDropdown {
	
	WebDriver driver;
	@BeforeClass
	public void browsersetup()
	{

		    driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.get("https://syntaxprojects.com/basic-select-dropdown-demo.php");
		    WebElement multiselectdropdownlist = driver.findElement(By.xpath("//select[@multiple='multiple']"));
		    Select dropdown = new Select(multiselectdropdownlist);
		    if(dropdown.isMultiple()) {
		    	dropdown.selectByVisibleText("California");
				dropdown.selectByVisibleText("Florida");
				dropdown.selectByVisibleText("Texas");	
			List<WebElement> selectedoptions = dropdown.getAllSelectedOptions();
			System.out.println("Selected values are:");	
			for(int i =0;i<selectedoptions.size();i++) {
				WebElement option = selectedoptions.get(i);
				System.out.println(option.getText());
			} 
			}	
		else  {
			System.out.println("This is Not a multi select dropdown");
			}
			
			driver.quit();
			
	}

		    
	} 

