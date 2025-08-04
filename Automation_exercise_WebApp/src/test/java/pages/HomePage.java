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
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import core.WebElementActionsUtilities;

public class HomePage {
	
	@FindBy (xpath = "//a[text()=' Home']")
	private WebElement home_button  ;

	@FindBy (xpath = "//a[text()=' Cart']")
	private WebElement cart_button ;

	@FindBy (xpath = "//a[text()=' Products']")
	private WebElement products_button ;
	
	@FindBy (xpath = "//a[text()=' Signup / Login']")
	private WebElement signup_login_button ;
	
	@FindBy (xpath = "//a[text()=' Contact us']")
	private WebElement contact_us_button ;
	
	@FindBy (xpath = "(//a[@data-parent='#accordian'])[1]")
	private WebElement women_category ;
	
	@FindBy (xpath = "(//a[text()='Dress '])[1]")
	private WebElement women_dress ;
	
	@FindBy (xpath = "//a[text()='Tops ']")
	private WebElement women_top ;
	
	@FindBy (xpath = "//a[text()='Saree ']")
	private WebElement women_saree;
	
	@FindBy (xpath = "(//a[@data-parent='#accordian'])[2]")
	private WebElement men_category;
	
	@FindBy (xpath = "//a[text()='Tshirts ']")
	private WebElement men_tshirt;
	
	@FindBy (xpath = "//a[text()='Jeans ']")
	private WebElement men_jeans;
	
	@FindBy (xpath = "(//a[@data-parent='#accordian'])[3]")
	private WebElement kids_category;
	
	@FindBy (xpath = "(//a[text()='Dress '])[2]")
	private WebElement kids_dress;
	
	@FindBy (xpath = "//a[text()='Tops & Shirts ']")
	private WebElement kids_tshirts;
	
	@FindBy (xpath = "//a[text()='Polo']")
	private WebElement polo_brand ;
	
	@FindBy (xpath = "//a[text()='H&M']")
	private WebElement hnm_brand ;
	
	@FindBy (xpath = "//a[text()='Madame']")
	private WebElement madame_brand ;
	
	@FindBy (xpath = "//a[text()='Mast & Harbour']")
	private WebElement harbour_brand  ;
	
	@FindBy (xpath = "//a[text()='Babyhug']")
	private WebElement babyhug_brand  ;
	
	@FindBy (xpath = "//a[text()='Allen Solly Junior']")
	private WebElement allensolly_brand  ;
	
	@FindBy (xpath = "//a[text()='Kookie Kids']")
	private WebElement kookie_brand  ;
	
	@FindBy (xpath = "//a[text()='Biba']")
	private WebElement biba_brand ;
	
	@FindBy (xpath = "//a[contains(text(),'Logged in as')]")
	private WebElement logged_as ;
	
	@FindBy (xpath = "//a[text()=' Delete Account']")
	private  WebElement delete_account_button ;
	
	@FindBy (partialLinkText = "Logged in as")
	private  WebElement verify_login ;
	
	@FindBy (partialLinkText = "Logout")
	private  WebElement logOutButton ;
	
	@FindBy (xpath = "//a[text()=' Delete Account']")
	private  WebElement deleteAccount ;

	@FindBy (xpath = "//div[@class='single-widget']/h2")
	private WebElement subscriptionHeader; 
	
	@FindBy (xpath = "//input[@id='susbscribe_email']")
	private WebElement subscriptionEmail; 
	
	@FindBy (xpath = "//button[@id='subscribe']")
	private WebElement subscriptionbutton; 
	
	@FindBy (xpath = "//div[@class='alert-success alert']")
	private WebElement subscribeSucessMsg; 
	
	@FindBy (xpath = "//i[@class='fa fa-plus-square']")
	private List<WebElement> viewProducts; 
	
	
	private Wait<WebDriver> wait ;

	private JavascriptExecutor javascriptExecutor;
	
	private SoftAssert softAssert;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
		softAssert = new SoftAssert();
	}
	
	
	public void clickOnHomeButton()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.home_button));
			this.home_button.click();
			System.out.println("Clicked on Home Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to clicked on Home Button");
			e.printStackTrace();
		}
	}
	
	public void clickOnProductsButton()
	{
		try{
			wait.until(ExpectedConditions.elementToBeClickable(this.products_button));
			this.products_button.click();
			System.out.println("Clicked on Products Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Clicked on Products Button");
			e.printStackTrace();
		}
	}
	
	public void clickOnCartButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.cart_button));
//			this.cart_button.click();
			WebElementActionsUtilities.clickOnElement(this.cart_button);
			System.out.println("Clicked on Cart Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Clicked on Cart Button");
			e.printStackTrace();
		}
	}
	
	public void clickOnSignupButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.signup_login_button));
			this.signup_login_button.click();
			System.out.println("Clicked on Home Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Clicked on Home Button");
			e.printStackTrace();
		}
	}
	
	public void clickOnContactUsButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.contact_us_button));
			this.contact_us_button.click();
			System.out.println("Clicked on Contact Us Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Clicked on Contact Us Button");
			e.printStackTrace();
		}
	}
	
	public void verifyHomePageIsDisplayed(WebDriver driver)
	{
		try
		{
			String currentURL = driver.getCurrentUrl();
			String pageTitle = driver.getTitle();
			softAssert.assertEquals(currentURL, "https://www.automationexercise.com/");
			softAssert.assertEquals(pageTitle, "Automation Exercise");
			System.out.println("Verifed Home Page Is Displayed");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify: home page is not displayed");
			e.printStackTrace();
		}
	}
	
	public void verifyLoggedInUser(String username)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.verify_login));
			Assert.assertEquals(this.verify_login.getText(), "Logged in as "+username);
			System.out.println("Verifed User has Logged in");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify User has Logged in");
			e.printStackTrace();
		}
	}
	
	public void clickOnLogOutButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.logOutButton));
			this.logOutButton.click();
			System.out.println("clicked On Log Out Button ");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.err.println("clicked On Log Out Button failed");
		}
	}
	
	public void clickOnDeleteAccountButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.deleteAccount));
			this.deleteAccount.click();
			System.out.println("clicked On Delete Button ");
		}
		catch(Exception e)// common handling for all exceptions
		{
			e.printStackTrace();
			System.err.println("clicked On Delete Button failed");
		}
	}
	
	public void scrollToFooter()
	{
		javascriptExecutor.executeScript("window.scrollBy(0,10000)");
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
	
	public void clickOnViewProduct(int productNo)
	{
		try
		{
			int clickindex = productNo - 1;
			this.viewProducts.get(clickindex).click();
			System.out.println("Clicked on View Product");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click on View Product");
			e.printStackTrace();
		}
	}
	
	
}
