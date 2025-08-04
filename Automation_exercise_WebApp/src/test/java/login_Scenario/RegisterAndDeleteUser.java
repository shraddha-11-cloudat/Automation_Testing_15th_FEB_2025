package login_Scenario;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import pages.AccountCreatedPage;
import pages.AccountDeletedPage;
import pages.HomePage;
import pages.Register_UserPage;
import pages.Signup_LoginPage;

public class RegisterAndDeleteUser {
	
	public static void main(String[] args) throws InterruptedException {
		
		String Username = "Shashank";
		String email_Address = "shankd123@gmail.com";
		String password = "Shanky@56";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.automationexercise.com/");
		driver.manage().window().maximize();
				
		HomePage homepage = new HomePage(driver);
		homepage.verifyHomePageIsDisplayed(driver);
		homepage.clickOnSignupButton();

		Signup_LoginPage signupAndLoginPage = new Signup_LoginPage(driver);
		signupAndLoginPage.verifyNewUserSignupLabel();
		signupAndLoginPage.sendSignUpName(Username);
		signupAndLoginPage.sendSignUpEmail(email_Address);
		signupAndLoginPage.clickOnSingUpButton();
		
		
		Register_UserPage registerUserPage = new Register_UserPage(driver);
		registerUserPage.verifyEnterAccountInfo();
		registerUserPage.verifyAccountNameAndEmail(Username, email_Address);
		registerUserPage.verifyAddressInfoLabel();
		
		AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver);
		accountCreatedPage.verifyMessageAndContinue();
		
		homepage.verifyLoggedInUser(Username);
		homepage.clickOnDeleteAccountButton();
		
		AccountDeletedPage accountDeletedPage = new AccountDeletedPage(driver);
		accountDeletedPage.verifyMessageAndContinue();
		
		driver.close();
		
		
	}
}
