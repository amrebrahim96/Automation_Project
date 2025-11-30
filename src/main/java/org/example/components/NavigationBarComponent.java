package org.example.components;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class NavigationBarComponent {
    WebDriver driver;

    //Constructor
    public NavigationBarComponent(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private final By HomeBotton = By.xpath("//a[.=' Home']");
    private final By ProductsBotton = By.cssSelector("[href=\"/products\"]");
    private final By CartBotton = By.xpath("//a[.=' Cart']");
    private final By SignupLoginBotton = By.xpath("//a[.=' Signup / Login']");
    private final By LogoutBotton = By.xpath("//a[.=' Logout']");
    private final By ContactUsBotton = By.xpath("//a[.=' Contact us']");
    private final By ApiTestingBotton = By.xpath("//a[.=' API Testing']");
    private final By TestCasesBotton = By.xpath("//a[.=' Test Cases']");
    private final By VideoTutorialsBotton = By.xpath("//a[.=' Video Tutorials']");
    private final By DeleteAccountBotton = By.xpath("//a[.=' Delete Account']");
    private final By HomePageLabel = By.cssSelector("h1 > span");
    private final By UserIcon = By.xpath("//*[contains(text(),'Logged in as')]");
    public final By addToCartButton = By.cssSelector("[data-product-id=\"1\"]");
    public final By  viewProductButton = By.cssSelector("[href=\"/product_details/1\"]");


//    private By viewProductButton(String name) {
//        return By.xpath("//div[@class='productinfo text-center']/a[@href='/product_details/" + name + "']");
//    }

    //Actions
    public NavigationBarComponent navigate() {
        driver.navigate().to("https://automationexercise.com/");
        return this;
    }

    public NavigationBarComponent clickHomeBotton() {
        driver.findElement(HomeBotton).click();
        if (!driver.findElement(HomePageLabel).isDisplayed()) {
            throw new AssertionError("Home page is not visible");
        }
        return this;

    }

    public NavigationBarComponent clickProductsBotton() {
        driver.findElement(ProductsBotton).click();
        return this;
    }

    public NavigationBarComponent clickCartBotton() {
        driver.findElement(CartBotton).click();
        return this;
    }

    public NavigationBarComponent clickSignupLoginBotton() {
        driver.findElement(SignupLoginBotton).click();
        return this;
    }

    public NavigationBarComponent clickLogoutBotton() {
        driver.findElement(LogoutBotton).click();
        return this;
    }

    public NavigationBarComponent clickContactUsBotton() {
        driver.findElement(ContactUsBotton).click();
        return this;
    }

    public NavigationBarComponent clickApiTestingBotton() {
        driver.findElement(ApiTestingBotton).click();
        return this;
    }

    public NavigationBarComponent clickTestCasesBotton() {
        driver.findElement(TestCasesBotton).click();
        return this;
    }

    public NavigationBarComponent clickVideoTutorialsBotton() {
        driver.findElement(VideoTutorialsBotton).click();
        return this;

    }

    public void clickDeleteAccountBotton() {
        driver.findElement(DeleteAccountBotton).click();
    }

    //Validation
    public boolean isUserIconDisplayed() {
        return driver.findElement(UserIcon).isDisplayed();
    }

    public NavigationBarComponent verifyUserIconDisplayed() {
        if (!isUserIconDisplayed()) {
            throw new AssertionError("User icon is not displayed");
        }
        return this;
    }

    public NavigationBarComponent verifyHomePageVisible() {
        if (!driver.findElement(HomePageLabel).isDisplayed()) {
            throw new AssertionError("Home page is not visible");
        }
        return this;
    }

    public NavigationBarComponent verifyCurrentUrl(String expectedUrl) {
        String actualUrl = driver.getCurrentUrl();
        if (!actualUrl.equals(expectedUrl)) {
            throw new AssertionError("Expected URL: " + expectedUrl + " but got: " + actualUrl);
        }
        return this;
    }
    public void   clickViewProductButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(viewProductButton));
        driver.findElement(viewProductButton).click();
    }


    public NavigationBarComponent hoverOverProduct(String blueTop) {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(viewProductButton)).perform();
        return this;
    }
    public void clickAddToCartButton() {
        driver.findElement(addToCartButton).click();
    }
}
