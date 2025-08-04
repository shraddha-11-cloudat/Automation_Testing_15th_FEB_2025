package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import core.WebElementActionsUtilities;

public class ProductsPage {
	
	@FindBy (xpath = "//a[contains(@class,'add-to-cart')]")
	private List<WebElement> addToCartProducts ;
	
	@FindBy (xpath = "//i[@class='fa fa-plus-square']")
	private List<WebElement> viewProducts; 
	
	@FindBy (xpath = "//input[@id='search_product']")
	private WebElement searchProducts; 
	
	@FindBy (xpath = "//button[@id='submit_search']")
	private WebElement searchButton; 
	
	@FindBy (xpath = "//div[@class='features_items']/h2")
	private WebElement allProductLabel; 

	private Wait<WebDriver> wait ;
	
	private JavascriptExecutor javascriptExecutor  ;
	public ProductsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		javascriptExecutor = (JavascriptExecutor) driver;
	}
	
	
	public void verifyProductsScreen()
	{
		try
		{
			Assert.assertEquals(this.allProductLabel.getText(), "ALL PRODUCTS");
			System.out.println("Verified Products page");
		}
		catch(Exception e)
		{
			System.err.println("Failed to verify Products page");
			e.printStackTrace();
		}
	}
	public void addProductToCart(WebDriver driver, int productNo)
	{
		try
		{
			int hoverIndex = (productNo - 1) * 2;
		    int clickIndex = hoverIndex + 1;
			Actions actions = new Actions(driver);
			this.scrollDown();
			actions.moveToElement(addToCartProducts.get(hoverIndex)).moveToElement(addToCartProducts.get(clickIndex)).build().perform();
			WebElementActionsUtilities.clickOnElement(this.addToCartProducts.get(clickIndex));
//			this.addToCartProducts.get(clickIndex).click();
			System.out.println("Successfully added product " + productNo + " to cart");
		}
		catch(Exception e)
		{
			System.err.println("FAiled to add products to cart");
			e.printStackTrace();
		}
	}
	
	public void clickOnViewProduct(int productNo)
	{
		try
		{
			int clickindex = productNo - 1;
			WebElementActionsUtilities.clickOnElement(this.viewProducts.get(clickindex));
//			this.viewProducts.get(clickindex).click();
			System.out.println("Clicked on View Product");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click on View Product");
			e.printStackTrace();
		}
	}
	
	public void clickOnSearchButton()
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.searchButton));
			WebElementActionsUtilities.clickOnElement(this.searchButton);
//			this.searchButton.click();
			System.out.println("Clicked on Search Button");
		}
		catch(Exception e)
		{
			System.err.println("Failed to click On SearchButton");
			e.printStackTrace();
		}
	}
	
	public void giveSearchInput(String searchItem)
	{
		try
		{
			wait.until(ExpectedConditions.visibilityOf(this.searchProducts));
			this.searchProducts.sendKeys(searchItem);
			System.out.println("Entered the Search Input");
		}
		catch(Exception e)
		{
			System.err.println("Failed to Enter the Search Input");
			e.printStackTrace();
		}
	}
	
	public void scrollDown()
	{
		try
		{
			Thread.sleep(2000);
			javascriptExecutor.executeScript("window.scrollBy(0,600)");
			Thread.sleep(2000);
		}
		catch(Exception e)
		{
			System.err.println("Failed to Enter the Search Input");
			e.printStackTrace();
		}
	}
	
	
}
