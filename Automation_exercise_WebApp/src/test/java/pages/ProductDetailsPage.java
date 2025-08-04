package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductDetailsPage {
	@FindBy (xpath = "//h2[text()='Blue Top']")
	private WebElement productHeader ;
	
	@FindBy (xpath = "//p[contains(text(),'Category: Women')]")
	private WebElement categoryText; 
	
	@FindBy (xpath = "//span[text()='Rs. 500']")
	private WebElement productPrice; 
	
	@FindBy (xpath = "//input[@id='quantity']")
	private WebElement quantityValue; 
	
	@FindBy (xpath = "//button[@class='btn btn-default cart']")
	private WebElement addToCartButton; 
	
	@FindBy (xpath = "//a[text()='Write Your Review']")
	private WebElement writeReviewLabel; 
	
	@FindBy (xpath = "//input[@id='name']")
	private WebElement yourNameField; 
	
	@FindBy (xpath = "//input[@id='email']")
	private WebElement yourEmailField; 
	
	@FindBy (xpath = "//textarea[@id='review']")
	private WebElement addReviewArea; 
	
	@FindBy (xpath = "(//div[@class='product-information']/p)[2]")
	private WebElement prodAvailability; 
	
	@FindBy (xpath = "(//div[@class='product-information']/p)[3]")
	private WebElement prodCondition; 
	
	@FindBy (xpath = "(//div[@class='product-information']/p)[4]")
	private WebElement productbrand; 
	
	@FindBy (xpath = "//button[@id='button-review']")
	private WebElement submitButton; 

	private Wait<WebDriver> wait ;
	
	public ProductDetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	
	public void verifyProductDetailsPage()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.addToCartButton));
			Assert.assertTrue(this.addToCartButton.isDisplayed());
			System.out.println("verified Product details Page");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product details Page");
			e.printStackTrace();
		}
	}
	
	public void verifyProductHeader()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.productHeader));
			Assert.assertEquals(this.productHeader.getText(),"Blue Top");
			System.out.println("verified Product header");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product header");
			e.printStackTrace();
		}
	}
	
	public void verifyProductCategory()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.categoryText));
			Assert.assertEquals(this.categoryText.getText(),"Category: Women > Tops");
			System.out.println("verified Product Category");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product Category");
			e.printStackTrace();
		}
	}
	
	public void verifyProductPrice()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.productPrice));
			Assert.assertEquals(this.productPrice.getText(),"Rs. 500");
			System.out.println("verified Product Price");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product Price");
			e.printStackTrace();
		}
	}
	
	public void verifyProductAvailability()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.prodAvailability));
			Assert.assertEquals(this.prodAvailability.getText(),"Availability: In Stock");
			System.out.println("verified Product Availability");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product Availability");
			e.printStackTrace();
		}
	}
	
	public void verifyProductCondition()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.prodCondition));
			Assert.assertEquals(this.prodCondition.getText(),"Condition: New");
			System.out.println("verified Product Condition");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product Condition");
			e.printStackTrace();
		}
	}
	
	public void verifyProductBrand()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.productbrand));
			Assert.assertTrue(this.productbrand.getText().contains("Polo"),"Failed to verify brand");
			System.out.println("verified Product Brand");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Product Brand");
			e.printStackTrace();
		}
	}
	
	public void sendUrNameForReview(String name)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.yourNameField));
			this.yourNameField.sendKeys(name);
			System.out.println("Email for review added/sent");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter email for review");
			e.printStackTrace();
		}
	}
	
	public void sendEmailforReview(String email)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.yourEmailField));
			this.yourEmailField.sendKeys(email);
			System.out.println("name for review added/sent");
		}
		catch(Exception e)
		{
			System.err.println("Failed to enter name for review");
			e.printStackTrace();
		}
	}
	
	public void sendYourReview(String review)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.addReviewArea));
			this.addReviewArea.sendKeys(review);
			System.out.println("Product Review for review added/sent");
		}
		catch(Exception e)
		{
			System.err.println("Failed to add product review");
			e.printStackTrace();
		}
	}
	
	public void clickOnSubmitButton()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.submitButton));
			this.submitButton.click();
			System.out.println("Clicked on Submit Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Click on Submit Button");
			e.printStackTrace();
		}
	}
	
	public void sendProductQuantity(String quantity)
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(this.quantityValue));
			this.quantityValue.sendKeys(quantity);
			System.out.println("Quantity added to product");
		}
		catch(Exception e)
		{
			System.err.println("Failed to add quantity to the product");
			e.printStackTrace();
		}
	}
	
	public void clickOnAddtoCart()
	{
		try {
			wait.until(ExpectedConditions.elementToBeClickable(this.addToCartButton));
			this.addToCartButton.click();
			System.out.println("Clicked on addToCart Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Click on addToCart Button");
			e.printStackTrace();
		}
	}
	
}
