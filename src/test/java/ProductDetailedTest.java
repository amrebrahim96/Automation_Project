import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductDetailedTest {
    WebDriver driver;
    // Tests
    @Test
    public void getProductDetailsTest() {
        new org.example.components.ProductDetailedPage(driver)
                .printAllProductDetails();
    }
    @Test
    public void verifyProductDetailsTest() {
        new org.example.components.ProductDetailedPage(driver)
                .verifyDetailEquals("name", "Blue Top")
                .verifyDetailEquals("category", "Category: Women > Tops")
                .verifyDetailEquals("price", "Rs. 500")
                .verifyDetailEquals("availability", "Availability: In Stock")
                .verifyDetailEquals("condition", "Condition: New")
                .verifyDetailEquals("brand", "Brand: Polo");
    }
    @Test
    public void addReviewTest() {
        org.example.components.ProductDetailedPage productPage = new org.example.components.ProductDetailedPage(driver);
        productPage.addReview("Amr Ebrahim", "amr.ebrahim.abdelrahman@gmail.com", "Fantastic"
        );
        String submissionMessage = productPage.validateReviewSubmissionMessage();
        if (!submissionMessage.equals("Thank you for your review.")) {
            throw new AssertionError("Expected review submission message to be 'Thank you for your review.' but was '" + submissionMessage + "'");
        }

    }//configuration and teardown
    @BeforeMethod
    public void setup() {
        // Initialize WebDriver and navigate to the product detailed page
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/product_details/1"); // Example URL

    }
    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
