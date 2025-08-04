package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class CartPage {
	
	
	@FindBy (xpath = "//u[contains(text(),'here')]")
	private WebElement click_here ;
	
	@FindBy (xpath = "//tr[contains(@id,'product')]//td")
	private List<WebElement> cart_products_details ;
	
	@FindBy (xpath = "//a[text()='Home']")
	private WebElement back_home ;
		
	@FindBy (xpath = "//a[text()='Proceed To Checkout']")
	private WebElement proceed_checkout ;
	
	
	@FindBy (xpath = "//p[@class='text-center']/b")
	private  WebElement emptyCart  ;
	
	@FindBy (xpath = "//table//tr[contains(@id,'product')]")
	private  List<WebElement> cartTable  ;
	
	@FindBy (xpath = "//div[@class='single-widget']/h2")
	private WebElement subscriptionHeader; 
	
	@FindBy (xpath = "//input[@id='susbscribe_email']")
	private WebElement subscriptionEmail; 
	
	@FindBy (xpath = "//button[@id='subscribe']")
	private WebElement subscriptionbutton; 
	
	@FindBy (xpath = "//div[@class='alert-success alert']")
	private WebElement subscribeSucessMsg; 
	
	@FindBy (xpath = "//li[@class='active']")
	private WebElement shoppingCartLabel; 

	private Wait<WebDriver> wait ;
	
	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	public void verifyCartPage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.shoppingCartLabel));
			Assert.assertEquals(this.shoppingCartLabel.getText(), "Shopping Cart");
			System.out.println(" verified Cart Page");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to verify Cart Page");
		}
	}
	
	public void verifyCartIsEmpty()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.click_here));
			String cartEmptyVerification = this.emptyCart.getText();
			Assert.assertEquals(cartEmptyVerification, "Cart is empty!");
			System.out.println(" verified Cart is empty");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to verify Cart is empty");
		}
	}
	
	public void clickOnHereLink()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.click_here));
			this.click_here.click();
			System.out.println(" Clicked on Here link");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to click on Here link");
		}
	}
	
	public void clickToNavigateHome()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.back_home));
			this.back_home.click();
			System.out.println(" Clicked To Navigate back Home");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println(" failed to click To Navigate Home");
		}
	}
	
	public void verifyProductDetailsinCart()
	{
		for(int i = 0; i<=cartTable.size(); i++ )
		{
			for(int j = 0; j<cart_products_details.size(); j++ )
			{
				System.out.print(cart_products_details.get(j).getText()+", ");
			}
			System.out.println();
		}
	}
	
	public void scrollToFooter()
	{
		javascriptExecutor.executeScript("window.scrollBy(0,200)");
	}
	
	public void verifySubcriptionLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.subscriptionHeader));
			SoftAssert softAssert = new SoftAssert();
			softAssert.assertEquals(this.subscriptionHeader.getText(), "SUBSCRIPTION");
			System.out.println("Verifed SUBSCRIPTION Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: SUBSCRIPTION is not displayed");
			e.printStackTrace();
		}
	}
	
	public void sendSubscriptionEmail(String email)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.subscriptionEmail));
			this.subscriptionEmail.sendKeys(email);
			System.out.println("Entered Email for subscription ");
		}
		catch(Exception e)// common handling for all exceptions
		{
			e.printStackTrace();
			System.err.println("Failed to enter Email for subscription");
		}
	}
	
	public void clickonSubscriptionButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.subscriptionbutton));
			this.subscriptionbutton.click();
			System.out.println("clicked on subscribe button ");
		}
		catch(Exception e)// common handling for all exceptions
		{
			e.printStackTrace();
			System.err.println("Failed to click on subscribe button");
		}
	}
	
	public void verifySubcribeSuccessMessage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.subscribeSucessMsg));
			softAssert.assertEquals(this.subscribeSucessMsg.getText(), "You have been successfully subscribed!");
			System.out.println("Verified: You have been successfully subscribed!");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify:You have been successfully subscribed!");
			e.printStackTrace();
		}
	}
	
	public void clickonProceedCheckout()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.proceed_checkout));
			this.proceed_checkout.click();
			System.out.println("clicked on proceed_checkout button ");
		}
		catch(Exception e)// common handling for all exceptions
		{
			e.printStackTrace();
			System.err.println("Failed to click on proceed_checkout button");
		}
	}
}
