package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUs {
    WebDriver driver;
   //Constructor
   public ContactUs handleAlert() {
       driver.switchTo().alert().accept();
       return this;
   }
    public ContactUs(WebDriver driver) {
        this.driver = driver;
    }
    //Locators
    private final By nameField = By.name("name");
    private final By emailField = By.name("email");
    private final By subjectField = By.name("subject");
    private final By messageField = By.name("message");
    private final By submitButton = By.name("submit");
    private final By successMessage = By.cssSelector(".status.alert.alert-success");
    //Success! Your details have been submitted successfully.
    //Actions
    public void fillContactForm(String name, String email, String subject, String message) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(subjectField).sendKeys(subject);
        driver.findElement(messageField).sendKeys(message);
        driver.findElement(submitButton).click();
        handleAlert();
    }
    //Validation
    public void checkContactUstMsg() {
        String expectedMessage = "Success! Your details have been submitted successfully.";
        String actualMessage = driver.findElement(successMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Deleted account message mismatch. Expected: " + expectedMessage + ", but got: " + actualMessage);
        }
    }


}
