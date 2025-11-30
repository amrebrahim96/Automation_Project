import org.example.components.CartPage;
import org.example.components.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartPageTest {
    WebDriver driver;

 //Tests
@Test
public void subscribeToNewsletterInCartPageTest() {
    new ProductPage(driver)
            .hoverOverProduct("Blue Top").clickaddToCartButton()
            .ClickViewCartButton();
    String testEmail = "amr.ebrahim.abdelrahman@gmail.com";
    String expectedMessage = "You have been successfully subscribed!";
    String actualMessage = new CartPage(driver)
            .subscribeToNewsletter(testEmail)
            .getSubscriptionSuccessMessage();
    if (!actualMessage.equals(expectedMessage)) {
        throw new AssertionError("Subscription message mismatch. Expected: " + expectedMessage + ", but got: " + actualMessage);
    }
}
@Test
public void verifyDeletingProductFromCartTest() {
    String productName = "Blue Top";
    new ProductPage(driver)
            .hoverOverProduct(productName).clickaddToCartButton()
            .ClickViewCartButton();
    CartPage cartPage = new CartPage(driver);
    cartPage.removeProductFromCart(productName).validateProductNotInCart(productName);

    }
    @Test
    public void verifyProductDetailsInCartTest() {
        String productName = "Blue Top";
        new ProductPage(driver)
                .hoverOverProduct(productName).clickaddToCartButton()
                .ClickViewCartButton();
        CartPage cartPage = new CartPage(driver);

        String actualName = cartPage.getProductDetailInCart(productName, "name");
        String actualPrice = cartPage.getProductDetailInCart(productName, "price");
        String actualTotalPrice = cartPage.getProductDetailInCart(productName, "total price");

        if (!actualName.equals(productName)) {
            throw new AssertionError("Product name mismatch. Expected: " + productName + ", but got: " + actualName);
        }
        if (!actualPrice.equals("Rs. 500")) {
            throw new AssertionError("Product price mismatch. Expected: Rs. 500, but got: " + actualPrice);
        }
        if (!actualTotalPrice.equals("Rs. 500")) {
            throw new AssertionError("Product total price mismatch. Expected: Rs. 500, but got: " + actualTotalPrice);
        }
    }



//configuration
 @BeforeMethod
 public void setup() {
     driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://automationexercise.com/products");
 }
  @AfterMethod
    public void teardown() {
        driver.quit();
    }
}




