package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ViewCartPage {
	//u[text()='View Cart']
	@FindBy (xpath = "//h4[text()='Added!']")
	private WebElement added_label ;
	
	@FindBy (xpath = "//div[@class='modal-body']/p[1]")
	private WebElement product_add_message ;
	
	@FindBy (xpath = "//u[text()='View Cart']")
	private WebElement view_cart ;
	
	@FindBy (xpath = "//button[text()='Continue Shopping']")
	private WebElement continue_shopping ;
	
	private Wait<WebDriver> wait ;
	
	public ViewCartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	
	public void verifyAddedLabel()
	{
		wait.until(ExpectedConditions.visibilityOf(this.added_label));
		if(added_label.getText().equals("Your product has been added to cart."))
		{
			System.out.println("Label/header displayed Correctly: " +added_label.getText());
		}
		else
		{
			System.out.println("Label/header did not display Correctly: "+added_label.getText());
		}
	}
	
	public void verifyProductAddedMsg()
	{
		wait.until(ExpectedConditions.visibilityOf(this.product_add_message));
		if(product_add_message.getText().equals("Your product has been added to cart."))
		{
			System.out.println("Message displayed Correctly: " +product_add_message.getText());
		}
		else
		{
			System.out.println("Message did not display Correctly: "+product_add_message.getText());
		}
		
	}
	
	public void clickOnViewCartButton()
	{
		wait.until(ExpectedConditions.elementToBeClickable(this.view_cart));
		
		if(this.view_cart.isDisplayed() == true)
		{
			this.view_cart.click();
		}
		else
		{
			System.out.println("Did not Click, View Cart, Button/ Link Issue");
		}
		
	}
	
	public void clickOnContinueShopping()
	{
		wait.until(ExpectedConditions.elementToBeClickable(this.continue_shopping));
		
		if(this.continue_shopping.isDisplayed() == true)
		{
			this.continue_shopping.click();
		}
		else
		{
			System.out.println("Did not Click, Continue shopping, Button/ Link Issue");
		}
	}
}
