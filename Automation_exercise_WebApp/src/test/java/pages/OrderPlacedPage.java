package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class OrderPlacedPage {

	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/h2/b")
	private WebElement orderPlaceLabel  ;
	
	@FindBy (xpath = "//div[contains(@class,'col-sm-9')]/p[1]")
	private WebElement ordermessagebody  ;
	
	@FindBy (linkText = "Download Invoice")
	private WebElement downloadButton  ;
	
	@FindBy (linkText = "Continue")
	private WebElement continueButton  ;
	
	private Wait<WebDriver> wait ;

	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public OrderPlacedPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	public void verifyOrderPlaceHeader()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.orderPlaceLabel));
			softAssert.assertEquals(this.orderPlaceLabel.getText(), "ORDER PLACED!");
			System.out.println("Verifed ORDER PLACED! label Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: ORDER PLACED! is not displayed");
			e.printStackTrace();
		}
	}
	
	public void verifyOrderPlaceBody()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.ordermessagebody));
			softAssert.assertEquals(this.ordermessagebody.getText(), "Congratulations! Your order has been confirmed!");
			System.out.println("Verifed Congratulations! Your order has been confirmed! Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify:Congratulations! Your order has been confirmed! is not displayed");
			e.printStackTrace();
		}
	}
	
	public void clickOnContinue()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.continueButton));
			this.continueButton.click();
			System.out.println("Clicked on Continue Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click on continue button");
			e.printStackTrace();
		}
	}
}
