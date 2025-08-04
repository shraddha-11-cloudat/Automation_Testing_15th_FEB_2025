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

public class PaymentPage {

	@FindBy (xpath = "//div[@class='step-one']/h2")
	private WebElement paymentLabel  ;
	
	@FindBy (name = "name_on_card")
	private WebElement nameOnCard  ;
	
	@FindBy (name = "card_number")
	private WebElement cardNumber  ;
	
	@FindBy (name = "cvc")
	private WebElement cvvNum  ;
	
	@FindBy (name = "expiry_month")
	private WebElement expirationMonth  ;
	
	@FindBy (name = "expiry_year")
	private WebElement expirationYear  ;
	
	@FindBy (xpath = "//button[@data-qa='pay-button']")
	private WebElement payConfirmORderButton  ;
	
	private Wait<WebDriver> wait ;

	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public PaymentPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	public void verifyPaymentLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.paymentLabel));
			softAssert.assertEquals(this.paymentLabel.getText(), "Payment");
			System.out.println("Verifed Payment label Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Payment is not displayed");
			e.printStackTrace();
		}
	}
	
	public void sendNameOnCard(String name)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.nameOnCard));
			this.nameOnCard.sendKeys(name);
			System.out.println("Entered Name on Card");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter Name on Card");
			e.printStackTrace();
		}
	}
	
	public void sendCardNumber(String cno)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.cardNumber));
			this.cardNumber.sendKeys(cno);
			System.out.println("Entered Card Number");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter Card Number ");
			e.printStackTrace();
		}
	}
	
	public void sendCVCNumber(String cvc)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.cvvNum));
			this.cvvNum.sendKeys(cvc);
			System.out.println("Entered CVC number ");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter cvc Number ");
			e.printStackTrace();
		}
	}
	
	public void sendExpiryMonth(String month)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.expirationMonth));
			this.expirationMonth.sendKeys(month);
			System.out.println("Entered Expiry Month");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter expiry month ");
			e.printStackTrace();
		}
	}
	
	public void sendExpiryYear(String yr)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.expirationYear));
			this.expirationYear.sendKeys(yr);
			System.out.println("Entered expiry year");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter expiry year ");
			e.printStackTrace();
		}
	}
	
	public void clickOnPayButton()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.payConfirmORderButton));
			this.payConfirmORderButton.click();
			System.out.println("Clicked on Pay and Confirm Order");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click on Pay and Confirm Order ");
			e.printStackTrace();
		}
	}
}
