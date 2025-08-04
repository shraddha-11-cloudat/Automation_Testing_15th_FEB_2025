package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import config.ConfigReader;
import config.EnviornmentConfig;

//Base / baseTest / DriverTest / DriverFActory
public class DriverFactory {
	
	public static WebDriver driver;
	public static EnviornmentConfig envConfig;
	
	// launchBrowser / browserSetup
	public void setup() 
	{
		envConfig = ConfigReader.getactiveEnviornment();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://www.automationexercise.com/");
		String baseURl = envConfig.getBaseURL();
		driver.get(baseURl);
		
		 // Create ChromeOptions with notification blocking
	    ChromeOptions options = new ChromeOptions();
	    
	    // Disable notifications
	    options.addArguments("--disable-notifications");
	    options.addArguments("--disable-extensions");
	    options.addArguments("--disable-popup-blocking");

	}
	
	
	// closeBrowser / endBrowser / endSession
	public void tearDown() 
	{
		if(driver != null) 
		{
			driver.quit();
		}
	}
	
}
