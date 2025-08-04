package login_Scenario;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.Signup_LoginPage;

public class RegisterExistingUser {
	public static void main(String[] args) {
		String Username = "Shashank";
		String email_Address = "shraddhadangi123@gmail.com";
		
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
		signupAndLoginPage.verifyExitingUserErrorMessage();
	
		driver.close();
	}
}
