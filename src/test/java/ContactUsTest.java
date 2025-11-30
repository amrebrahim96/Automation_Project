import org.example.components.ContactUs;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ContactUsTest {
    WebDriver driver;
    //Tests
    @Test
public void fillContactForm() {
        new ContactUs(driver)
                .fillContactForm("Amr", "john.doe@example.com", "Test Subject", "This is a test message");
        new ContactUs(driver)
                .checkContactUstMsg();
    }
    //configuration
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/contact_us");
    }
}
