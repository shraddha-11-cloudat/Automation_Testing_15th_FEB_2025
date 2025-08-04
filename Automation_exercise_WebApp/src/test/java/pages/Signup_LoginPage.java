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

public class Signup_LoginPage {
	
	@FindBy (xpath = "//input[@data-qa='login-email']")
	private WebElement login_email  ;

	@FindBy (xpath = "//input[@data-qa='login-password']")
	private WebElement login_password ;

	@FindBy (xpath = "//button[@data-qa='login-button']")
	private WebElement login_button ;
	
	@FindBy (xpath = "//input[@data-qa='signup-email']")
	private WebElement signup_email ;
	
	@FindBy (xpath = "//input[@name='name']")
	private WebElement signup_name ;
	
	@FindBy (xpath = "//button[text() = 'Signup']")
	private WebElement signup_button ;
	
	@FindBy (xpath = "//div[@class='signup-form']/h2")
	private WebElement newUserSignupLabel;
	
	@FindBy (xpath = "//div[@class='login-form']/h2")
	private WebElement loginAccountLabel;
	
	@FindBy (xpath = "//form[@action='/signup']/p")
	private WebElement exitingUserErrorMessage;
	
	@FindBy (xpath = "(//form[@method='POST']/p)[1]")
	private WebElement incorrectErrorMsg;
	
	private Wait<WebDriver> wait ;
	
	public Signup_LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	
	public void sendLoginEmail(String email)
	{
		wait.until(ExpectedConditions.visibilityOf(this.login_email));
		this.login_email.sendKeys(email);
	}
	public void sendLoginPassword(String password)
	{
		wait.until(ExpectedConditions.visibilityOf(this.login_password));
		this.login_password.sendKeys(password);
	
	}
	public String sendSignUpEmail(String email)
	{
		wait.until(ExpectedConditions.visibilityOf(this.signup_email));
		this.signup_email.sendKeys(email);
		return email;
	}
	
	public String sendSignUpName(String name)
	{
		wait.until(ExpectedConditions.visibilityOf(this.signup_name));
		this.signup_name.sendKeys(name);
		return name;
	}
	
	public void clickOnSingUpButton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(this.signup_button));
		this.signup_button.click();
	}
	
	public void clickOnLoginButton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(this.login_button));
		this.login_button.click();
	}
	
	public void verifyNewUserSignupLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.newUserSignupLabel));
			Assert.assertEquals(this.newUserSignupLabel.getText(), "New User Signup!");
			System.out.println("Verified  is visible");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify 'New User Signup!' label");
			e.printStackTrace();
		}
	}
	public void verifyExitingUserErrorMessage()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.exitingUserErrorMessage));
			Assert.assertEquals(this.exitingUserErrorMessage.getText(), "Email Address already exist!");
			System.out.println("Verified error message " +this.exitingUserErrorMessage.getText());	
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify error message " +this.exitingUserErrorMessage.getText());
			e.printStackTrace();
		}
	}
	
	public void verifyloginAccountLabel()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.loginAccountLabel));
			Assert.assertEquals(this.loginAccountLabel.getText(), "Login to your account");
			System.out.println("Label Displayed Correctly : " +this.loginAccountLabel.getText());	
	
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Login to your Account label");
			e.printStackTrace();
		}
		
	}
	
	public void verifyIncorrectLoginMsg()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.incorrectErrorMsg));
			Assert.assertEquals(this.incorrectErrorMsg.getText(), "Your email or password is incorrect!");
			System.out.println("Error message for incorrect login is visible");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify error message for incorrect login");
			e.printStackTrace();
		}
	}
}
