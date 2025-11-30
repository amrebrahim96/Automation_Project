package org.example.components;
import org.hamcrest.Condition;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignUpLoginPage {
    WebDriver driver;
    WebDriverWait wait;

    //Constructor
    public SignUpLoginPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //Locators
    private final By loginEmailField= By.cssSelector("[data-qa=\"login-email\"]");
    private final By loginPasswordField= By.cssSelector("[data-qa=\"login-password\"]");
    private final By loginButton= By.cssSelector("[data-qa=\"login-button\"]");
    private final By signupEmailField= By.cssSelector("[data-qa=\"signup-email\"]");
    private final By signupNameField= By.cssSelector("[data-qa=\"signup-name\"]");
    private final By signupButton= By.cssSelector("[data-qa=\"signup-button\"]");
    private final By Signuplabel = By.cssSelector("[.signup-form > h2 ]");
    private final By loginErrorMessage = By.cssSelector(".login-form p");
    private final By signupErrorMessage = By.cssSelector("[style=\"color: red;\"]");
    private final By logoutButton = By.cssSelector("a[href=\"/logout\"]");
    private final By loggedInAsText = By.xpath("//a[contains(text(),'Logged in as')]");

    //Actions
    public SignUpLoginPage enterLoginEmail(String email) {
        driver.findElement(loginEmailField).sendKeys(email);
        return this;
    }
    public SignUpLoginPage enterLoginPassword(String password) {
        driver.findElement(loginPasswordField).sendKeys(password);
        return this;
    }
    public SignUpLoginPage clickLoginButton() {
        driver.findElement(loginButton).click();
        return this;}
    public SignUpLoginPage enterSignupName(String name) {
        driver.findElement(signupNameField).sendKeys(name);
        return this;}
    public SignUpLoginPage enterSignupEmail(String email) {
        driver.findElement(signupEmailField).sendKeys(email);
        return this;}
    public SignUpLoginPage clickSignupButton() {
        driver.findElement(signupButton).click();
        return this;}
    public SignUpLoginPage clickLogoutButton() {
        driver.findElement(By.cssSelector("a[href=\"/logout\"]")).click();
        return this;}
    //Validations
    public SignUpLoginPage verifySignupLabelIsVisible() {
        if (!driver.findElement(Signuplabel).isDisplayed()) {
            throw new AssertionError("Signup label is not visible");
        }
        return this;
    }
    public SignUpLoginPage verifyLoginErrorMessage(String expectedMessage) {
        String actualMessage = driver.findElement(loginErrorMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Expected login error message: " + expectedMessage + " but got: " + actualMessage);
        }
        return this;
    }
    public SignUpLoginPage verifySignupErrorMessage(String expectedMessage) {
        String actualMessage = driver.findElement(signupErrorMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Expected signup error message: " + expectedMessage + " but got: " + actualMessage);
        }
        return this;
    }
    public SignUpLoginPage isloggedIn(String expectedMessage){
        String actualMessage = driver.findElement(loginErrorMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Expected login success message: " + expectedMessage + " but got: " + actualMessage);
        }
        return this;
    } {

    }

    public void isLoggedOut(String url) {
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.equals(url)) {
            throw new AssertionError("Expected URL after logout: " + url + " but got: " + currentUrl);
        }

    }
    public boolean isLoggedInAsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInAsText)).isDisplayed();
    }
}
