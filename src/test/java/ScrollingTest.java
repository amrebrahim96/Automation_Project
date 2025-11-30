import org.example.components.Scrolling;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScrollingTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");
    }

    @Test
    public void verifyScrollUpAndDownUsingArrow() {
        Scrolling scroll = new Scrolling(driver);

        // Scroll down to bottom
        scroll.scrollToBottom();
        Assert.assertTrue(scroll.isSubscriptionVisible(), "Subscription section NOT visible");

        // Click arrow up
        scroll.clickArrowUp();
        Assert.assertTrue(scroll.isTopTextVisible(), "Top page text NOT visible after scrolling up");
    }
    @Test
    public void verifyScrollUpAndDownWithoutArrow() {
        Scrolling scroll = new Scrolling(driver);

        // Scroll down
        scroll.scrollToBottom();
        Assert.assertTrue(scroll.isSubscriptionVisible(), "Subscription section NOT visible");

        // Scroll up without arrow
        scroll.scrollUpWithoutArrow();
        Assert.assertTrue(scroll.isTopTextVisible(), "Top page text NOT visible after scrolling up");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
