import org.example.components.CartPage;
import org.example.components.SignUpLoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    WebDriver driver;

    //Tests
    @Test
    public void ValidateLoginWithCorrectEmailAndPassword() {
        new SignUpLoginPage(driver)
                .enterLoginEmail("testdepi@gmail.com")
                .enterLoginPassword("Ahmed")
                .clickLoginButton().isLoggedInAsVisible();
    }
    @Test
    public void subscribeToNewsletterInHomePageTest() {
        new SignUpLoginPage(driver)
                .enterLoginEmail("testdepi@gmail.com")
                .enterLoginPassword("Ahmed")
                .clickLoginButton();
        String testEmail = "amr.ebrahim.abdelrahman@gmail.com";
        String expectedMessage = "You have been successfully subscribed!";
        String actualMessage = new CartPage(driver)
                .subscribeToNewsletter(testEmail)
                .getSubscriptionSuccessMessage();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Subscription message mismatch. Expected: " + expectedMessage + ", but got: " + actualMessage);
        }}
    @Test
    public void ValidateLoginWithIncorrectEmailAndPassword() {
        new SignUpLoginPage(driver)
                .enterLoginEmail("testdepi@gmail.com")
                .enterLoginPassword("WrongPassword")
                .clickLoginButton()
                .verifyLoginErrorMessage("Your email or password is incorrect!");
    }
    @Test
    public void ValidateLogoutFunctionality() {
        new SignUpLoginPage(driver)
                .enterLoginEmail("testdepi@gmail.com")
                .enterLoginPassword("Ahmed")
                .clickLoginButton()
                .clickLogoutButton()
                .isLoggedOut("https://automationexercise.com/login");
    }


    //configuration
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/login");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
   }
}