import org.example.components.NavigationBarComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NavigationBarTest {
    WebDriver driver;
    //Tests
    @Test
public void verifyTestCaseButtonNavigation() {
    new NavigationBarComponent(driver)
            .clickTestCasesBotton().verifyCurrentUrl("https://automationexercise.com/test_cases");
}
    @Test
    public void verifyAllProductsAndProductDetailPage() {
        new NavigationBarComponent(driver)
                .clickProductsBotton().verifyCurrentUrl("https://automationexercise.com/products")
                .clickViewProductButton();
    }





    //configuration

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }

}
