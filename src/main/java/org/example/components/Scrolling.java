package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
    WebDriver driver;

    // Locators
    private final By subscriptionText = By.xpath("//h2[text()='Subscription']");
    private final By arrowUpButton = By.id("scrollUp");
    private final By topText = By.xpath("//*[contains(text(),'Full-Fledged practice website for Automation Engineers')]");

    // Constructor
    public Scrolling(WebDriver driver) {
        this.driver = driver;
    }
    //Actions
    public Scrolling scrollToBottom() {
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(subscriptionText)).perform();
        return this;
    }
    public Scrolling clickArrowUp() {
        driver.findElement(arrowUpButton).click();
        return this;
    }
    public Scrolling scrollToBottomWithputArrow() {
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(subscriptionText)).perform();
        return this;
    }

    public Scrolling scrollUpWithoutArrow() {
        Actions actions = new Actions(driver);
        actions.scrollByAmount(0, -1000).perform(); // negative Y scrolls up
        return this;
    }
    //Validation

    public boolean isTopTextVisible() {
        return driver.findElement(topText).isDisplayed();
    }
    public boolean isSubscriptionVisible() {
        return driver.findElement(subscriptionText).isDisplayed();
    }
}
