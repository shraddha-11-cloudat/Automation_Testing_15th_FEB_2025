package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class ContactUsPage {
	
	@FindBy (xpath = "//div[@class='contact-form']/h2")
	private WebElement getInTouchLabel; 
	
	@FindBy (xpath = "//div[@class='col-sm-12']/h2")
	private WebElement contactUsLabel; 
	
	@FindBy (name = "name")
	private WebElement contact_name; 
	
	@FindBy (name = "email")
	private WebElement contact_email; 
	
	@FindBy (name = "subject")
	private WebElement subject; 
	
	@FindBy (id = "message")
	private WebElement contact_mesage; 
	
	@FindBy (name = "submit")
	private WebElement submit; 
	
	
	@FindBy (xpath = "(//div[contains(@class,'alert-success')])[1]")
	private WebElement successMesg; 
	
	@FindBy (xpath = "//div[@id='form-section']//span")
	private WebElement homeButton; 
	
			
			
	private Wait<WebDriver> wait ;

	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public ContactUsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	public void verifyContactUsLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.contactUsLabel));
			softAssert.assertEquals(this.contactUsLabel.getText(), "CONTACT US");
			System.out.println("Verified: CONTACT US label");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify:CONTACT US label");
			e.printStackTrace();
		}
	}
	
	public void verifyGetInTouchLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.getInTouchLabel));
			softAssert.assertEquals(this.getInTouchLabel.getText(), "GET IN TOUCH");
			System.out.println("Verified: GET IN TOUCH label");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify:GET IN TOUCH label");
			e.printStackTrace();
		}
	}
	
	public void sendName(String name)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.contact_name));
			this.contact_name.sendKeys(name);
			System.out.println("Verified: Name input");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Name input");
			e.printStackTrace();
		}
	}
	
	public void sendEmail(String email)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.contact_email));
			this.contact_email.sendKeys(email);
			System.out.println("Verified: Email input");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Email input");
			e.printStackTrace();
		}
	}
	
	public void sendSubject(String subject)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.subject));
			this.subject.sendKeys(subject);
			System.out.println("Verified: subject input");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: subject input");
			e.printStackTrace();
		}
	}
	
	public void sendMessage(String msg)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.contact_mesage));
			this.contact_mesage.sendKeys(msg);
			System.out.println("Verified: Message input");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Message input");
			e.printStackTrace();
		}
	}
	
	public void clickOnSubmit()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.submit));
			this.submit.click();
			System.out.println("Verified: click submit");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: clikc submit");
			e.printStackTrace();
		}
	}
	
	public void verifySuccessContactMessg()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.successMesg));
			softAssert.assertEquals(this.successMesg.getText(), "Success! Your details have been submitted successfully.");
			System.out.println("Verified: Success! Your details have been submitted successfully.");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify:Success! Your details have been submitted successfully.");
			e.printStackTrace();
		}
	}
	
	public void clickOnHomeButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.homeButton));
			this.homeButton.click();
			System.out.println("Verified:click on home button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: click on home button");
			e.printStackTrace();
		}
	}
}
