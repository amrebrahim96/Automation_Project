import org.example.components.CartPage;
import org.example.components.NavigationBarComponent;
import org.example.components.ProductPage;
import org.example.components.SignUpLoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest {
    WebDriver driver;



    @Test
    public void searchProductsandVerifyCartAfterLogin(){
        ProductPage productPage = new ProductPage(driver);
        Assert.assertTrue(productPage.isAllProductsPageVisible(), "ALL PRODUCTS page not visible");
        productPage.enterSearchProduct("Blue Top");
        Assert.assertTrue(productPage.isSearchedProductsVisible(), "'SEARCHED PRODUCTS' header not visible");
        String productName = "Blue Top";
        new ProductPage(driver)
                .hoverOverProduct(productName).clickaddToCartButton()
                .ClickViewCartButton();
        new NavigationBarComponent(driver).clickSignupLoginBotton();
        new SignUpLoginPage(driver)
                .enterLoginEmail("depideepi@gmail.com")
                .enterLoginPassword("password")
                .clickLoginButton();
        new NavigationBarComponent(driver).clickCartBotton();
        CartPage cartPage = new CartPage(driver); // You need to create CartPage POM
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty after login");

    }
    @Test
    public void VerifySearchFunctionality() {
        new ProductPage(driver)
                .enterSearchProduct("Blue Top")
                .isItemAddedLabelDisplayed();
    }
    @Test
    public void verifyCategoryProducts() {
        ProductPage category = new ProductPage(driver);
        Assert.assertTrue(category.isCategoriesVisible(), "Categories NOT visible!");
        category.clickCategory("Women");
        category.clickSubCategory("Women", "Dress");
        ProductPage page = new ProductPage(driver);
        Assert.assertEquals(
                page.getCategoryHeaderText(),
                "WOMEN - DRESS PRODUCTS",
                "Incorrect category page title!"
        );
        category.clickCategory("Men");
        category.clickSubCategory("Men", "Tshirts");
        Assert.assertEquals(
                page.getCategoryHeaderText(),
                "MEN - TSHIRTS PRODUCTS",
                "Navigation to Men subcategory failed!"
        );
    }
    @Test
    public void verifyBrandProductNavigation() {
        ProductPage home = new ProductPage(driver);
        ProductPage products = new ProductPage(driver);
        Assert.assertTrue(products.isBrandsVisible(), "Brands section NOT visible!");
        products.clickBrand("Polo");
        Assert.assertTrue(products.isBrandPageOpened("Polo"), "Polo brand page NOT opened!");
        Assert.assertTrue(products.areProductsVisible(), "No products shown for Polo!");
        products.clickBrand("H&M");
        Assert.assertTrue(products.isBrandPageOpened("H&M"), "H&M brand page NOT opened!");
        Assert.assertTrue(products.areProductsVisible(), "No products shown for H&M!");
    }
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

