import org.example.components.SignUpLoginPage;
import org.example.components.SignUpPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterTest {
    WebDriver driver;
    @Test
    public void validRegisterTest() {
        new SignUpLoginPage (driver)

                .enterSignupName("Ahmed")
                .enterSignupEmail("testdepi@gmail.com")
                .clickSignupButton();
                 SignUpPage signup =new SignUpPage(driver);
        signup.fillSignUpForm("Ahmed",5,"April",1996,
                        true,true,"Ahmed",
                        "Smith","123 Street","New York",
                        "United States","california","Egypt","My Address"
                ,125,111111
                ).clickCreateAccountButton()
                .isAccountCreated("ACCOUNT CREATED!");
    }
    @Test
    public void VerifyRegisterWithExistingEmail(){
        new SignUpLoginPage (driver)
                .enterSignupName("Ahmed")
                .enterSignupEmail("testdepi@gmail.com")
                .clickSignupButton()
                .verifySignupErrorMessage("Email Address already exist!");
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
