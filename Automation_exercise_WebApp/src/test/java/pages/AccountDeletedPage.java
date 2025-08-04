package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AccountDeletedPage {
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/h2/b")
	private  WebElement account_message ;
	
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/p[1]")
	private  WebElement messageTitle ;
	
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/p[2]")
	private  WebElement messageBody ;
	
	@FindBy (linkText = "Continue")
	private  WebElement continue_button ;
	
	SoftAssert softassert;
private Wait<WebDriver> wait ;
	
	public AccountDeletedPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		softassert = new SoftAssert();
	}
	
	public void verifyAccountDeletedHeader()
	{
		try
		{
			softassert.assertEquals(this.account_message.getText(), "ACCOUNT DELETED!");
			System.out.println(" verified Account Deleted Header");
			softassert.assertAll();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to verify Account Deleted Header");
		}
	}
	
	public void verifyAccountDeletedTitle()
	{
		try
		{
			softassert.assertTrue(this.messageTitle.getText().contains("permanently deleted!"),"failed to verify account deleted title");
			System.out.println(" verified Account Created Title");
			softassert.assertAll();
		}
		catch(Exception e)
		{
			System.err.println(" failed to verify Account Deleted Title");
			e.printStackTrace();	
		}

	}
	
	public void verifyAccountDeletedMessageBody()
	{
		try
		{
			softassert.assertEquals(this.messageBody.getText(), "You can create new account to take advantage of member privileges to enhance your online shopping experience with us.");
			System.out.println(" verified Account Deleted Message Body");
			softassert.assertAll();
		}
		catch(Exception e)
		{
			System.err.println(" failed to verify Account Deleted Message Body");
			e.printStackTrace();
		}
		
	}
	
	public void verifyMessageAndContinue()
	{
		try
		{
			this.verifyAccountDeletedHeader();
			this.verifyAccountDeletedTitle();
			this.verifyAccountDeletedMessageBody();
			this.clickOnContinueButton();
			System.out.println(" Verified Account Deleted Message and click on Continue");
		}
		catch(Exception e)
		{
			System.err.println(" failed to verify Account Deleted Message and click on Continue");
			e.printStackTrace();
		}
	}
	
	public void clickOnContinueButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.continue_button));
			this.continue_button.click();
			System.out.println("Verified click on Continue");
		}
		catch(Exception e)
		{
			System.err.println(" Failed to click On Continue Button");
			e.printStackTrace();
		}
	}
}
