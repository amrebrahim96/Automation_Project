package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignUpPage {
    WebDriver driver;
    //Constructor
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }
    //Locators
    private final By nameField = By.cssSelector("input[data-qa='name']");
    private final By emailField = By.cssSelector("input[data-qa='email']");
    private final By passwordField = By.cssSelector("input[data-qa='password']");
    private final By daysDropdown = By.cssSelector("select[data-qa='days']");
    private final By monthsDropdown = By.cssSelector("select[data-qa='months']");
    private final By yearsDropdown = By.cssSelector("select[data-qa='years']");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");
    private final By firstNameField = By.cssSelector("input[data-qa='first_name']");
    private final By lastNameField = By.cssSelector("input[data-qa='last_name']");
    private final By companyField = By.cssSelector("input[data-qa='company']");
    private final By address1Field = By.id("address1");
    private final By address2Field = By.id("address2");
    private final By countryDropdown = By.cssSelector("select[data-qa='country']");
    private final By stateField = By.cssSelector("input[data-qa='state']");
    private final By cityField = By.cssSelector("input[data-qa='city']");
    private final By zipcodeField = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumberField = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedMessage = By.tagName("b");
    private final By continueButton = By.cssSelector("[data-qa=\"continue-button\"]");

    //Actions
    private SignUpPage chooseTitle(String title) {
        By titleLocator = By .xpath("//input[@value='" + title + "']");
        driver.findElement(titleLocator).click();
        return this;
    }

    public SignUpPage fillSignUpForm(String password, int day, String month, int year,
                                     boolean subscribeNewsletter, boolean receiveOffers, String firstName,
                                     String lastName, String company, String address1, String address2,
                                     String country, String state, String city, int zipcode,
                                     int mobileNumber) {
      
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(daysDropdown).sendKeys(String.valueOf(day));
        driver.findElement(monthsDropdown).sendKeys(month);
        driver.findElement(yearsDropdown).sendKeys(String.valueOf(year));
        if (subscribeNewsletter) {
            driver.findElement(newsletterCheckbox).click();
        }
        if (receiveOffers) {
            driver.findElement(offersCheckbox).click();
        }
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(companyField).sendKeys(company);
        driver.findElement(address1Field).sendKeys(address1);
        driver.findElement(address2Field).sendKeys(address2);
        driver.findElement(countryDropdown).sendKeys(country);
        driver.findElement(stateField).sendKeys(state);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(zipcodeField).sendKeys(String.valueOf(zipcode));
        driver.findElement(mobileNumberField).sendKeys(String.valueOf(mobileNumber));
        return this;
    }
    public SignUpPage clickCreateAccountButton() {
        driver.findElement(createAccountButton).click();
        return this;
    }
    public void clickContinueButton() {
        driver.findElement(continueButton).click();
    }
    public SignUpPage enterNameAndEmail(String name, String email) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        return this;
    }



    //Validations
    public boolean isAccountCreated(String expectedMessage) {
        String actualMessage = driver.findElement(accountCreatedMessage).getText();
        return actualMessage.equals(expectedMessage);
    }
}
