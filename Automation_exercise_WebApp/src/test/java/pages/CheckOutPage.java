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
import org.testng.asserts.SoftAssert;

public class CheckOutPage {
	@FindBy (xpath = "//h4[text()='Checkout']")
	private WebElement checkout_label ;
	
	@FindBy (xpath = "//div[@class='modal-body']/p[1]")
	private WebElement registerMessg ;
	
	@FindBy (xpath = "//u[text()='Register / Login']")
	private WebElement registerButton ;
	
	@FindBy (xpath = "//button[text()='Continue On Cart']")
	private WebElement continueCart_button ;
	
	private Wait<WebDriver> wait ;
	
	private SoftAssert softassert;
	
	public CheckOutPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		softassert = new SoftAssert();
	}
	
	public void verifyCheckoutLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.checkout_label));
			Assert.assertEquals(this.checkout_label.getText(), "Checkout");
			System.out.println("Label/header displayed Correctly: " +checkout_label.getText());
		}
		catch(Exception e)
		{
			System.out.println("Label/header did not display Correctly: "+checkout_label.getText());
			e.printStackTrace();
		}
	}
	
	public void verifyRegistrationMsg()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.registerMessg));
			softassert.assertEquals(this.registerMessg.getText(), "Register / Login account to proceed on checkout.");
			System.out.println("Message displayed Correctly: " +registerMessg.getText());
		}
		catch(Exception e)
		{
			System.out.println("Message did not display Correctly: "+registerMessg.getText());
			e.printStackTrace();
		}
		
	}
	
	public void clickOnRegisterButton()
	{
		try
		{
			wait.until(ExpectedConditions.elementToBeClickable(this.registerButton));
			softassert.assertTrue(this.registerButton.isDisplayed());
			this.registerButton.click();
			System.out.println("Clicked Register / Login Button");
		}
		catch(Exception e)
		{
			System.out.println("Did not Click Register / Login Button");
			e.printStackTrace();
		}
		
	}
}
