import org.example.components.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.example.components.NavigationBarComponent;



public class CheckoutTest {
    WebDriver driver;

    //Tests
    @Test
    public void verifyRegisterBeforeCheckout() {
        new SignUpLoginPage (driver)
                .enterSignupName("Ahmed")
                .enterSignupEmail("depideepi@gmail.com")
                .clickSignupButton();
        SignUpPage signup =new SignUpPage(driver);
        signup.fillSignUpForm("password",5,"April",1996,
                        true,true,"fName",
                        "lName","company","address1",
                        "address2","country","state","city"
                        ,125,111111
                ).clickCreateAccountButton()
                .clickContinueButton();
        String productName = "Blue Top";
        new ProductPage(driver)
                .hoverOverProduct(productName).clickaddToCartButton()
                .ClickViewCartButton();
        new CartPage(driver).proceedToCheckout();
        new CheckoutPage(driver)
                .verifyDeliveryAddressTheSameBillingAddress().wrightComment("Fantastic");
        new CheckoutPage(driver).clickPlaceOrderButton();
        new CheckoutPage(driver).fillCardData("Ahmed", "123456789012", "123", "12", "2025")
                .clickPayAndConfirmButton();
        new CheckoutPage(driver).checkOrderSuccessMsg();
        new CheckoutPage(driver).clickDownloadInvoiceButton();
        new NavigationBarComponent(driver).clickDeleteAccountBotton();
        new CheckoutPage(driver).checkDeletedAccountMsg();
        new CheckoutPage(driver).clickContinueAfterDeleted();
    }
    @Test
    public void verifyLoginBeforeCheckout() {
        new SignUpLoginPage(driver)
                .enterLoginEmail("depideepi@gmail.com")
                .enterLoginPassword("password")
                .clickLoginButton();
        String productName = "Blue Top";
        new ProductPage(driver)
                .hoverOverProduct(productName).clickaddToCartButton()
                .ClickViewCartButton();
        new CartPage(driver).proceedToCheckout();
        new CheckoutPage(driver)
                .verifyDeliveryAddressTheSameBillingAddress().wrightComment("Fantastic");
        new CheckoutPage(driver).clickPlaceOrderButton();
        new CheckoutPage(driver).fillCardData("Ahmed", "123456789012", "123", "12", "2025")
                .clickPayAndConfirmButton();
        new CheckoutPage(driver).checkOrderSuccessMsg();
        new CheckoutPage(driver).clickDownloadInvoiceButton();
        new NavigationBarComponent(driver).clickDeleteAccountBotton();
        new CheckoutPage(driver).checkDeletedAccountMsg();
        new CheckoutPage(driver).clickContinueAfterDeleted();
    }
    @Test
    public void verifyPlaceOrderRegisterWhileCheckout() {
      new  NavigationBarComponent(driver).clickProductsBotton();
        String productName = "Blue Top";
        new ProductPage(driver)
                .hoverOverProduct(productName).clickaddToCartButton()
                .ClickViewCartButton();
        new CartPage(driver).proceedToCheckout();
        new CheckoutPage(driver).clickLoginRegisterButton();
        new SignUpLoginPage (driver)

                .enterSignupName("Ahmed")
                .enterSignupEmail("depideepi@gmail.com")
                .clickSignupButton();
        SignUpPage signup =new SignUpPage(driver);
        signup.fillSignUpForm("password",5,"April",1996,
                        true,true,"fName",
                        "lName","company","address1",
                        "address2","country","state","city"
                        ,125,111111
                ).clickCreateAccountButton()
                .clickContinueButton();
        new NavigationBarComponent(driver).clickCartBotton();
        new CartPage(driver).proceedToCheckout();
        new CheckoutPage(driver)
                .verifyDeliveryAddressTheSameBillingAddress().wrightComment("Fantastic");
        new CheckoutPage(driver).clickPlaceOrderButton();
        new CheckoutPage(driver).fillCardData("Ahmed", "123456789012", "123", "12", "2025")
                .clickPayAndConfirmButton();
        new CheckoutPage(driver).checkOrderSuccessMsg();
        new CheckoutPage(driver).clickDownloadInvoiceButton();
        new NavigationBarComponent(driver).clickDeleteAccountBotton();
        new CheckoutPage(driver).checkDeletedAccountMsg();
        new CheckoutPage(driver).clickContinueAfterDeleted();
    }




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