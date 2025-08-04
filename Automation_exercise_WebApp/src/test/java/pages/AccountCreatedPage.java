package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class AccountCreatedPage {
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/h2/b")
	private  WebElement account_message ;
	
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/p[1]")
	private  WebElement messageTitle ;
	
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/p[2]")
	private  WebElement messageBody ;
	
	@FindBy (linkText = "Continue")
	private  WebElement continue_button ;
	
	private Wait<WebDriver> wait ;
	
	public AccountCreatedPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	
	public void verifyAccountCreatedHeader()
	{
		try
		{
			Assert.assertEquals(this.account_message.getText(), "ACCOUNT CREATED!");
			System.out.println(" verified Account Created Header");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to verify Account Created Header");
		}
	}
	
	public void verifyAccountCreatedTitle()
	{
		try
		{
			Assert.assertEquals(this.messageTitle.getText(), "Congratulations! Your new account has been successfully created!");
			System.out.println(" verified Account Created Title");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to verify Account Created Title");
		}
	}
	
	public void verifyAccountCreatedMessageBody()
	{
		try
		{
			Assert.assertEquals(this.messageBody.getText(), "You can now take advantage of member privileges to enhance your online shopping experience with us.");
			System.out.println(" verified Account Created Message Body");
		}
		catch(Exception e)
		{
			System.err.println(" Failed to verify Account Created Message Body");
			e.printStackTrace();
			
		}
	}
	
	public void verifyMessageAndContinue()
	{
		try
		{
				this.verifyAccountCreatedHeader();
				this.verifyAccountCreatedTitle();
				this.verifyAccountCreatedMessageBody();
				this.clickOnContinueButton();
				System.out.println("Verified Account Created Message and click on Continue");
		}
		catch(Exception e)
		{
			System.err.println(" Failed to verify Account Created Message and click on Continue");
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
