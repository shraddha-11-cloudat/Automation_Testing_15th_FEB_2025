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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Register_UserPage {
	@FindBy (xpath = "//div[@class='login-form']/h2/b")
	private WebElement enter_acc_info ;
	
	@FindBy (xpath = "//input[@id='id_gender1']")
	private WebElement title_Mr ;
	
	@FindBy (xpath = "//input[@id='name']")
	private WebElement get_name ;
		
	@FindBy (xpath = "//input[@id='id_gender2']")
	private WebElement title_Mrs;
	
	@FindBy (xpath = "//input[@id='email']")
	private WebElement get_email ;
	
	@FindBy (xpath = "//input[@id='password']")
	private WebElement password;
	
	@FindBy (xpath = "//input[@id='newsletter']")
	private WebElement newsletter_checkbox;
	
	@FindBy (xpath = "//input[@id='optin']")
	private WebElement special_offers_checkbox;
	
	@FindBy (xpath = "//select[@id='days']")
	private  WebElement birthDay;
	
	@FindBy (xpath = "//select[@id='months']")
	private  WebElement birthMonth;
	
	@FindBy (xpath = "//select[@id='years']")
	private  WebElement birthYear;
	
	@FindBy (xpath = "//input[@id='first_name']")
	private WebElement firstname ;
	
	@FindBy (xpath = "//input[@id='last_name']")
	private  WebElement lastname ;
	
	@FindBy (xpath = "//input[@id='company']")
	private  WebElement company ;
	
	@FindBy (xpath = "//input[@id='address1']")
	private  WebElement address_line1 ;
	
	@FindBy (xpath = "//input[@id='address2']")
	private  WebElement address_line2 ;
	
	@FindBy (xpath = "//select[@id='country']")
	private  WebElement country ;
	
	@FindBy (xpath = "//input[@id='state']")
	private  WebElement state ;
	
	@FindBy (xpath = "//input[@id='city']")
	private  WebElement city ;
	
	@FindBy (xpath = "//input[@id='zipcode']")
	private  WebElement zipcode ;
	
	@FindBy (xpath = "//input[@id='mobile_number']")
	private  WebElement mobile_Number ;
	
	@FindBy (xpath = "//button[text()='Create Account']")
	private  WebElement Create_Account ;
	
	@FindBy (xpath = "//b[text()='Address Information']")
	private WebElement address_info;
	
	private Wait<WebDriver> wait ;
	
	private WebDriver driver ;
	
	private JavascriptExecutor javascriptExecutor;

	public Register_UserPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
	}
	
	public void verifyEnterAccountInfo()
	{
		try
		{
			String verify_text = enter_acc_info.getText();
			Assert.assertEquals(verify_text, "ENTER ACCOUNT INFORMATION");
			System.out.println("Verified that 'ENTER ACCOUNT INFORMATION' is visible ");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify that 'ENTER ACCOUNT INFORMATION' is visible");
			e.printStackTrace();
		}
	}
	

	public void clickOntitle_Mr()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.title_Mr));
			this.title_Mr.click();
			System.out.println("Clicked on title Mr");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Click on title Mr");
			e.printStackTrace();
		}
	}
	
	public void clickOntitle_Mrs()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.title_Mrs));
			this.title_Mrs.click();
			System.out.println("Clicked on title Mrs");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Click on title Mrs");
			e.printStackTrace();
		}
	}
	
	public void verifyAccountNameAndEmail(String username, String emailAddress)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.get_name));
	
			String actual_Username = get_name.getAttribute("value");
			String actual_email = get_email.getAttribute("value");
			SoftAssert softassert = new SoftAssert();
			softassert.assertEquals(actual_Username, username);
			softassert.assertEquals(actual_email , emailAddress);
			System.out.println("Verified account name and email");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Verify account name and email");
			e.printStackTrace();
		}
		
	}
	
	public void clickOnNewletterCheckBox()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.newsletter_checkbox));
			this.newsletter_checkbox.click();
			System.out.println("clicked On Newsletter CheckBox");
		}
		catch(Exception e)
		{
			System.err.println("Failed to clickon Newsletter CheckBox");
			e.printStackTrace();
		}
	}
	
	public void clickOnSpecialOffersCheckBox()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.special_offers_checkbox));
			this.special_offers_checkbox.click();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void sendPassword(String password)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.password));
			this.password.sendKeys(password);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
	}
	
	public void selectBirthDay(String day)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.password));
			Select day_obj = new Select(birthDay);
			day_obj.selectByVisibleText(day);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
	}
	public void selectBirthYear(String year)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.password));
			Select year_obj = new Select(birthYear);
			year_obj.selectByVisibleText(year);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	
	}
	public void selectBirthMonth(String month)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.password));
			Select month_obj = new Select(birthMonth);
			month_obj.selectByVisibleText(month);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void enterAccountDetails(String password, String birthDay,String birthMonth, String birthyear)
	{
		try
		{
			this.clickOntitle_Mr();
			this.sendPassword(password);
			this.selectBirthDay(birthDay);
			this.selectBirthMonth(birthMonth);
			this.selectBirthYear(birthyear);
			javascriptExecutor.executeScript("window.scrollBy(0,500)");
			this.clickOnNewletterCheckBox();
			this.clickOnSpecialOffersCheckBox();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void verifyAddressInfoLabel()
	{
		try
		{
			String verify_text = address_info.getText();
			Assert.assertEquals(verify_text,"ADDRESS INFORMATION");
			System.out.println("Address information Label is present");
		}
		catch(Exception e)
		{
			System.out.println("Address information Label Not visible");
			e.printStackTrace();
		}
	}
	
	public void enterAddressInformation(String firstname, String lastname, String address1, 
										String address2, String company, String country, 
										String state, String city, String zip, String mobno)
	{
		try
		{
			this.firstname.sendKeys(firstname);
			this.lastname.sendKeys(lastname);
			this.company.sendKeys(company);
			this.address_line1.sendKeys(address1);
			this.address_line2.sendKeys(address2);
			javascriptExecutor.executeScript("window.scrollBy(0,500)");
			this.country.sendKeys(country);
			this.state.sendKeys(state);
			this.city.sendKeys(city);
			this.zipcode.sendKeys(zip);
			this.mobile_Number.sendKeys(mobno);
			System.out.println("All the address details sent to input fields");
		}
		catch(Exception e)
		{
			System.out.println("Failed to send the address details to input fields");
			e.printStackTrace();
		}
	}
		
		public void clickOnCreateAccountButton()
		{
			try
			{
				javascriptExecutor.executeScript("window.scrollBy(0,200)");
				this.Create_Account.click();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
	}
}



