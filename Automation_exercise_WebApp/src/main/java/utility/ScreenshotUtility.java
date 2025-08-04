package utility;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	
	public static void captureScreenhsot(WebDriver driver, String scenarioName)
	{
		LocalDateTime now = LocalDateTime.now();
	    String timeStamp = now.format(DateTimeFormatter.ofPattern("dd_MM_yyyy HH-mm-ss"));
	    scenarioName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
	    
	    String screenShotName =  scenarioName + "_" + timeStamp + ".png";
	    String path ="target/AllureScreenshot/" + screenShotName ;
		TakesScreenshot t = (TakesScreenshot) driver;
		File srcFile = t.getScreenshotAs(OutputType.FILE);
		File destFile =  Paths.get(path).toFile();
		try
		{
			 FileHandler.copy(srcFile, destFile);
		}
		catch(IOException e)
		{
			 System.err.println("Failed to copy the Screenshot");
			 e.printStackTrace();
		}
//		 FileUtils.copyFile(srcFile, destFile);
		 
	}
}
