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

public class AddressDetailsPage {

	@FindBy (xpath = "(//div[@class='step-one'])[1]")
	private WebElement addDetailLabel  ;

	@FindBy (xpath = "(//div[@class='step-one'])[2]")
	private WebElement reviewOrderLabel ;

	@FindBy (xpath = "//textarea[@name='message']")
	private WebElement commentBox ;
	
	@FindBy (xpath = "//div[@id='cart_info']//td")
	private List<WebElement> productTable  ;
	
	@FindBy (xpath = "//ul[@id='address_delivery']//li")
	private List<WebElement> deliveryaddress  ;
	
	@FindBy (xpath = "//ul[@id='address_invoice']//li")
	private List<WebElement> billingaddress  ;
	
	@FindBy (linkText = "Place Order")
	private WebElement placeOrderButton ;
	
	private Wait<WebDriver> wait ;

	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public AddressDetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	public void clickPlaceOrderButton()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.placeOrderButton));
			this.placeOrderButton.click();
			System.out.println("Clicked on place order Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to clicked on place order Button");
			e.printStackTrace();
		}
	}
	
	public void sendCommentBox(String comment)
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.commentBox));
			this.commentBox.sendKeys(comment);
			System.out.println("Enterred comments");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter comments");
			e.printStackTrace();
		}
	}
	
	public void verifyaddDetailLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.addDetailLabel));
			softAssert.assertEquals(this.addDetailLabel.getText(), "Address Details");
			System.out.println("Verifed Address Details label Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Address Details is not displayed");
			e.printStackTrace();
		}
	}
	
	
	public void verifyReviewOrderLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.reviewOrderLabel));
			softAssert.assertEquals(this.reviewOrderLabel.getText(), "Review Your Order");
			System.out.println("Verifed Review Your Order label Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: Review Your Order is not displayed");
			e.printStackTrace();
		}
	}
	
	public void verifyDeliveryAddress()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(this.deliveryaddress));
			//add code to verify delivery address 
			System.out.println("Verifed delivery address Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: delivery address is not displayed");
			e.printStackTrace();
		}
	}
	
	public void verifyBillingAddress()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(this.billingaddress));
			//add code to verify billing address 
			System.out.println("Verifed billing address Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: billing address is not displayed");
			e.printStackTrace();
		}
	}
}
