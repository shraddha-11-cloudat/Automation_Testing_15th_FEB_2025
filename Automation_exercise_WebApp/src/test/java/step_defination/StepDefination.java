 package step_defination;

import java.util.Map;

import org.openqa.selenium.Alert;

import core.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountCreatedPage;
import pages.AccountDeletedPage;
import pages.AddressDetailsPage;
import pages.CartPage;
import pages.CheckOutPage;
import pages.ContactUsPage;
import pages.HomePage;
import pages.OrderPlacedPage;
import pages.PaymentPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import pages.Register_UserPage;
import pages.Signup_LoginPage;
import pages.ViewCartPage;

public class StepDefination extends DriverFactory {
	
	private HomePage homepage;
	private Signup_LoginPage signupAndLoginPage ;
	private Register_UserPage registerUserPage ;
	private AccountCreatedPage accountCreatedPage;
	private AccountDeletedPage accountDeletedPage;
	private Signup_LoginPage signup_LoginPage;
	private ProductsPage productsPage;
	private ProductDetailsPage productDetailsPage;
	private CartPage cartPage;
	private ViewCartPage viewCartPage;
	private CheckOutPage checkOutPage;
	private AddressDetailsPage addressDetailsPage;
	private PaymentPage paymentPage;
	private OrderPlacedPage orderPlacedPage;
	private ContactUsPage contactUsPage;
	
	@Given("I am on home page")
	public void userOnHomePage()
	{
		homepage = new HomePage(driver);
		homepage.verifyHomePageIsDisplayed(driver);
	}
	
	@When("I click on Signup button")
	public void iClickonSignuporLoginButton()
	{
		homepage = new HomePage(driver);
		homepage.clickOnSignupButton();
	}
	
	@Then("I verify New User Signup is visible")
	public void verify_Signup_Label()
	{
		signupAndLoginPage = new Signup_LoginPage(driver);
		signupAndLoginPage.verifyNewUserSignupLabel();
	}
	
	@When("I enter name {string} and email address {string}")
	public void enterNameandEmail(String name, String email)
	{
		signupAndLoginPage = new Signup_LoginPage(driver);
		signupAndLoginPage.sendSignUpName(name);
		signupAndLoginPage.sendSignUpEmail(email);
	}
	
	@When("I click Signup button")
	public void clickSignupButton()
	{
		signupAndLoginPage = new Signup_LoginPage(driver);
		signupAndLoginPage.clickOnSingUpButton();
	}
	
	@Then("I verify that ENTER ACCOUNT INFORMATION is visible")
	public void verify_EnterAccount_label()
	{
		registerUserPage = new Register_UserPage(driver);
		registerUserPage.verifyEnterAccountInfo();
	}
	
	@When("I fill details for New user account")
	public void fillDetailsNewAccount(DataTable dataTable)
	{
		// Key , Value
		Map<String, String> userInfo = dataTable.asMap();
		registerUserPage = new Register_UserPage(driver);
		registerUserPage.verifyAccountNameAndEmail(userInfo.get("Name"), userInfo.get("Email"));
		registerUserPage.enterAccountDetails(userInfo.get("Password"), userInfo.get("birthDay"),userInfo.get("birthMonth"), userInfo.get("birthyear"));
		registerUserPage.verifyAddressInfoLabel();
		registerUserPage.enterAddressInformation(userInfo.get("First name"), userInfo.get("Last name"),userInfo.get("Address"),
												userInfo.get("Address2"), userInfo.get("Company"),userInfo.get("Country"),
												userInfo.get("State"), userInfo.get("City"),userInfo.get("Zipcode"),
												userInfo.get("Mobile Number"));
		
	}
	
	@When("I click Create Account button")
	public void clickOnCreateAccountButton()
	{
		registerUserPage = new Register_UserPage(driver);
		registerUserPage.clickOnCreateAccountButton();
	}
	
	@Then("I verify that ACCOUNT CREATED! is visible")
	public void verify_AccountCreated_Message()
	{
		accountCreatedPage = new AccountCreatedPage(driver);
		accountCreatedPage.verifyAccountCreatedHeader();
		accountCreatedPage.verifyAccountCreatedTitle();
		accountCreatedPage.verifyAccountCreatedMessageBody();
	}
	
	@When("I click Continue button")
	public void clickOnContinueButton()
	{
		accountCreatedPage = new AccountCreatedPage(driver);
		accountCreatedPage.clickOnContinueButton();
	}
	
	@Then("I verify that Logged in as {string} is visible")
	public void verify_User_LoggedIN(String name)
	{
		homepage = new HomePage(driver);
		homepage.verifyLoggedInUser(name);
	}
	
	@When("I click Delete Account button")
	public void deleteAccount()
	{
		homepage = new HomePage(driver);
		homepage.clickOnDeleteAccountButton();
	}
	
	@Then("I verify that ACCOUNT DELETED! is visible and click Continue button")
	public void verifyDeleteAndContinue()
	{
		accountDeletedPage = new AccountDeletedPage(driver);
		accountDeletedPage.verifyMessageAndContinue();
	}
	
	@Then("I verify Login to account is visible")
	public void verifyLoginAccountLabel()
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.verifyloginAccountLabel();
	}
	
	@When("I enter correct {string} and {string}")
	public void enterEmailandPassword(String eid, String pw)
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.sendLoginEmail(eid);
		signup_LoginPage.sendLoginPassword(pw);
	}

	@When("I click login button")
	public void clickLoginButton()
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.clickOnLoginButton();
	}
	
	@Then("I verify that Logged in as {string} is visible and logout")
	public void verifyLoginUsername(String un)
	{
		homepage = new HomePage(driver);
		homepage.verifyLoggedInUser(un);
		homepage.clickOnLogOutButton();
	}
	
	//  Scenario: Login User with incorrect email and password
	@When("I enter incorrect {string} and {string}")
	public void enterInvalidAccount(String eid, String pw)
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.sendLoginEmail(eid);
		signup_LoginPage.sendLoginPassword(pw);
	}
	
	@Then("I verify error message is visible")
	public void veridyErrorMsg()
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.verifyIncorrectLoginMsg();
	}
	
	
//	Scenario: Register User with existing email
	@When("I enter {string} and {string}")
	public void enterExsitingUser(String n, String eid)
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.sendSignUpName(n);
		signup_LoginPage.sendSignUpEmail(eid);
	}
	
	@Then("I verify error Email Address already exist!")
	public void verifyEmailAlreadyExists()
	{
		signup_LoginPage = new Signup_LoginPage(driver);
		signup_LoginPage.verifyExitingUserErrorMessage();
	}
	
	//  Scenario: Verify All Products and product detail page
	@When("I click on Products button")
	public void clickProductsButton()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnProductsButton();
	}
	
	@Then("I verify ALL PRODUCTS page is visible")
	public void verifyProductsPage()
	{
		productsPage = new ProductsPage(driver);
		productsPage.verifyProductsScreen();
	}
	
	@When("I click on View Product of first product")
	public void selectFirstProduct()
	{
		productsPage = new ProductsPage(driver);
		productsPage.clickOnViewProduct(1);
	}
	
	@Then("I have landed to product detail page")
	public void verifyProductsDetailsPage()
	{
		productDetailsPage = new ProductDetailsPage(driver);
		productDetailsPage.verifyProductDetailsPage();
	}
	
	@Then("I verify product details")
	public void verifyProductsDetails()
	{
		productDetailsPage = new ProductDetailsPage(driver);
		productDetailsPage.verifyProductHeader();
		productDetailsPage.verifyProductCategory();
		productDetailsPage.verifyProductPrice();
		productDetailsPage.verifyProductAvailability();
		productDetailsPage.verifyProductCondition();
		productDetailsPage.verifyProductBrand();
	}
	
	//  Scenario: Verify Subscription in home page
	
	@When("I scroll down to footer on home page")
	public void scrollDownToFooter()
	{
		homepage = new HomePage(driver); 
		homepage.scrollToFooter();
	}
	
	@Then("I verify text SUBSCRIPTION")
	public void verifySubscripLabel()
	{
		homepage = new HomePage(driver); 
		homepage.verifySubcriptionLabel();
	}
	
	@When("I enter email address {string} and click arrow button")
	public void enterEmailToSubscribe(String e)
	{
		homepage = new HomePage(driver); 
		homepage.sendSubscriptionEmail(e);
		homepage.clickonSubscriptionButton();
		
	}
	
	@Then("I verify success message is visible")
	public void verifySubscription()
	{
		homepage = new HomePage(driver); 
		homepage.verifySubcribeSuccessMessage();
	}
	
	
//  Scenario: Verify Subscription in Cart page
	
	@When("I click Cart button")
	public void goToCartPage()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnCartButton();
		cartPage = new CartPage(driver);
		cartPage.verifyCartPage();
	}
	
	@When("I scroll down to footer on Cart Page")
	public void scrollDowntoFooter()
	{
		cartPage = new CartPage(driver);
		cartPage.scrollToFooter();
	}
	
	@Then("I verify text SUBSCRIPTION on Cart Page")
	public void verifySubscripLabelCart()
	{
		cartPage = new CartPage(driver);
		cartPage.verifySubcriptionLabel();
	}
	
	@When("I enter email address {string} and click arrow button on Cart Page")
	public void enterEmailToSubscribeCart(String e)
	{
		cartPage = new CartPage(driver);
		cartPage.sendSubscriptionEmail(e);
		cartPage.clickonSubscriptionButton();
		
	}
	
	@Then("I verify success message is visible on Cart Page")
	public void verifySubscriptionCart()
	{
		cartPage = new CartPage(driver);
		cartPage.verifySubcribeSuccessMessage();
	}
	
	//Scenario: Add Products in Cart
	
	@When("I hover over first product and click Add to cart")
	public void addFirstProduct()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnProductsButton();
		productsPage = new ProductsPage(driver);
		productsPage.verifyProductsScreen();
		productsPage.scrollDown();
		productsPage.addProductToCart(driver, 1);
	}
	
	@When("I click Continue Shopping button")
	public void clickContinueShoping()
	{
		viewCartPage = new ViewCartPage(driver);
		viewCartPage.verifyAddedLabel();
		viewCartPage.verifyProductAddedMsg();
		viewCartPage.clickOnContinueShopping();
	}
	
	@When("I hover over second product and click Add to cart")
	public void addSecondProduct()
	{
		productsPage = new ProductsPage(driver);
		productsPage.verifyProductsScreen();
		productsPage.addProductToCart(driver, 2);
	}
	
	@When("I click View Cart button")
	public void clickViewCart()
	{
		viewCartPage = new ViewCartPage(driver);
		viewCartPage.verifyAddedLabel();
		viewCartPage.verifyProductAddedMsg();
		viewCartPage.clickOnViewCartButton();
	}
	
	@Then("I verify details of products")
	public void verifyProdDetails()
	{
		cartPage = new CartPage(driver);
		cartPage.verifyCartPage();
		cartPage.verifyProductDetailsinCart();
	}
	
//	  Scenario: Verify Product quantity in Cart
	
	@When("I click View Product for any product on home page")
	public void viewAnyProduct()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnViewProduct(3);
	}
	
	@Then("I verify product detail is opened")
	public void verifyProductDetailScreen()
	{
		productDetailsPage = new ProductDetailsPage(driver);
		productDetailsPage.verifyProductDetailsPage();
	}
	
	@When("I increase quantity to {string}")
	public void increaseQuantity(String q)
	{
		productDetailsPage = new ProductDetailsPage(driver);
		productDetailsPage.sendProductQuantity(q);
	}
	
	@When("I click Add to cart button")
	public void addProductoCart()
	{
		productDetailsPage = new ProductDetailsPage(driver);
		productDetailsPage.clickOnAddtoCart();
	}
	
//	  Scenario: Place Order: Register while Checkout
	
	
	@When("I add products to cart")
	public void cartSomeproduct()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnProductsButton();
		productsPage = new ProductsPage(driver);
		productsPage.verifyProductsScreen();
		productsPage.addProductToCart(driver, 1);
		viewCartPage = new ViewCartPage(driver);
		viewCartPage.verifyAddedLabel();
		viewCartPage.verifyProductAddedMsg();
		viewCartPage.clickOnContinueShopping();
	}
	
	@When("I click Proceed To Checkout")
	public void gotoCart()
	{
		cartPage = new CartPage(driver);
		cartPage.clickonProceedCheckout();
	}
	
	@When("I click Register button")
	public void registerUser()
	{
		checkOutPage = new CheckOutPage(driver);
		checkOutPage.clickOnRegisterButton();
	}
	
	@When("I fill all details in Signup and create account")
	public void fillDetailsOfUser(DataTable dataTable)
	{
		Map<String, String> userInfo = dataTable.asMap();
		signupAndLoginPage = new Signup_LoginPage(driver);
		signupAndLoginPage.verifyNewUserSignupLabel();
		signupAndLoginPage.sendSignUpName(userInfo.get("Name"));
		signupAndLoginPage.sendSignUpEmail(userInfo.get("Email"));
		signupAndLoginPage.clickOnSingUpButton();
		registerUserPage = new Register_UserPage(driver);
		registerUserPage.verifyEnterAccountInfo();
		registerUserPage.verifyAccountNameAndEmail(userInfo.get("Name"), userInfo.get("Email"));
		registerUserPage.enterAccountDetails(userInfo.get("Password"), userInfo.get("birthDay"),userInfo.get("birthMonth"), userInfo.get("birthyear"));
		registerUserPage.verifyAddressInfoLabel();
		registerUserPage.enterAddressInformation(userInfo.get("First name"), userInfo.get("Last name"),userInfo.get("Address"),
												userInfo.get("Address2"), userInfo.get("Company"),userInfo.get("Country"),
												userInfo.get("State"), userInfo.get("City"),userInfo.get("Zipcode"),
												userInfo.get("Mobile Number"));
		registerUserPage.clickOnCreateAccountButton();
	}
	
	@Then("I verify account is created and continue, verify Logged in as {string}")
	public void verifyAccountandContinue(String n)
	{
		accountCreatedPage = new AccountCreatedPage(driver);
		accountCreatedPage.verifyMessageAndContinue();
		homepage = new HomePage(driver);
		homepage.verifyLoggedInUser(n);
	}
	
	@Then("I verify Address Details and Review Your Order")
	public void verifyLabelAddressDetails()
	{
		addressDetailsPage= new AddressDetailsPage(driver);
		addressDetailsPage.verifyaddDetailLabel();
		addressDetailsPage.verifyReviewOrderLabel();
	}
	
	@When("I enter description {string} and click Place Order")
	public void addCommentandPlaceOrder(String c)
	{
		addressDetailsPage= new AddressDetailsPage(driver);
		addressDetailsPage.sendCommentBox(c);
		addressDetailsPage.clickPlaceOrderButton();
		
	}
	
	@When("I enter payment details: {string}, {string}, {string}, {string}, {string}")
	public void enterCardDetails(String n, String cd, String cvv, String mon, String year)
	{
		paymentPage = new PaymentPage(driver);
		paymentPage.verifyPaymentLabel();
		paymentPage.sendNameOnCard(n);
		paymentPage.sendCardNumber(cd);
		paymentPage.sendCVCNumber(cvv);
		paymentPage.sendExpiryMonth(mon);
		paymentPage.sendExpiryYear(year);
		
	}
	
	@When("I click Pay and Confirm Order button")
	public void clickPaymentButton()
	{
		paymentPage = new PaymentPage(driver);
		paymentPage.clickOnPayButton();
	}
	
	@Then("I verify order Placed and Click on Continue")
	public void verifyOrderPlace()
	{
		orderPlacedPage = new OrderPlacedPage(driver);
		orderPlacedPage.verifyOrderPlaceHeader();
		orderPlacedPage.verifyOrderPlaceBody();
		orderPlacedPage.clickOnContinue();
		
	}
	
	// Scenario: Verify Contact Us form
	
	@When("I Click on Contact Us button")
	public void goTOContactUs()
	{
		homepage = new HomePage(driver); 
		homepage.clickOnContactUsButton();
	}
	
	@Then("I verify GET IN TOUCH is visible")
	public void verifyGetinTouch()
	{
		contactUsPage = new ContactUsPage(driver);
		contactUsPage.verifyContactUsLabel();
		contactUsPage.verifyGetInTouchLabel();
		
	}
	
	@When("I  Enter {string}, {string}, {string} and {string}")
	public void enterMessage(String a, String b, String c, String d)
	{
		contactUsPage = new ContactUsPage(driver);
		contactUsPage.sendName(a);
		contactUsPage.sendEmail(b);
		contactUsPage.sendSubject(c);
		contactUsPage.sendMessage(d);
	}
	
	@When("I Click Submit button")
	public void hitSubmit()
	{
		contactUsPage = new ContactUsPage(driver);
		contactUsPage.clickOnSubmit();
	}
	
	@When("I Click OK button")
	public void hitOkay()
	{
		driver.switchTo().alert().accept();
	}
	
	@Then("I  Verify success message Success! is displayed")
	public void verifyMessage()
	{
		contactUsPage = new ContactUsPage(driver);
		contactUsPage.verifySuccessContactMessg();
	}
	@When("I Click Home button")
	public void goTOHome()
	{
		contactUsPage = new ContactUsPage(driver);
		contactUsPage.clickOnHomeButton();
	}
	
	@Then("I verify that landed to home page successfully")
	public void verifyHomePage()
	{
		homepage = new HomePage(driver); 
		homepage.verifyHomePageIsDisplayed(driver);
	}
}
