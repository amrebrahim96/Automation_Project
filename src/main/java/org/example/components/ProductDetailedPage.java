package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailedPage {
    WebDriver driver;

    //Constructor
    public ProductDetailedPage(WebDriver driver) {
        this.driver = driver;

    }
    //locators
    private final By productNameLabel = By.cssSelector(".product-information > h2");
    private final By productCategoryLabel = By.cssSelector(".product-information > p:nth-of-type(1)");
    private final By productPriceLabel = By.cssSelector(".product-information > span span");
    private final By productAvailabilityLabel = By.cssSelector(".product-information > p:nth-of-type(2)");
    private final By productConditionLabel = By.cssSelector(".product-information > p:nth-of-type(3)");
    private final By productBrandLabel = By.cssSelector(".product-information > p:nth-of-type(4)");
    private final By reviewNameInput = By.id("name");
    private final By reviewEmailInput = By.id("email");
    private final By reviewTextInput = By.id("review");
    private final By submitReviewButton = By.id("button-review");
    private final By reviewSubmissionMessage = By.cssSelector("#review-section span");
    //Actions
 public String getDetailsOfProduct(String detail) {
        return switch (detail.toLowerCase()) {
            case "name" -> driver.findElement(productNameLabel).getText();
            case "category" -> driver.findElement(productCategoryLabel).getText();
            case "price" -> driver.findElement(productPriceLabel).getText();
            case "availability" -> driver.findElement(productAvailabilityLabel).getText();
            case "condition" -> driver.findElement(productConditionLabel).getText();
            case "brand" -> driver.findElement(productBrandLabel).getText();
            default -> throw new IllegalArgumentException("Invalid detail: " + detail);
        };
    }
public void addReview(String name, String email, String reviewText) {
        driver.findElement(reviewNameInput).sendKeys(name);
        driver.findElement(reviewEmailInput).sendKeys(email);
        driver.findElement(reviewTextInput).sendKeys(reviewText);
        driver.findElement(submitReviewButton).click();
    }
    //Validations
    public String validateReviewSubmissionMessage() {
        return driver.findElement(reviewSubmissionMessage).getText();
    }
    public ProductDetailedPage verifyDetailEquals(String detail, String expectedValue) {
        String actualValue = getDetailsOfProduct(detail);
        if (!actualValue.equals(expectedValue)) {
            throw new AssertionError("Expected " + detail + " to be '" + expectedValue + "' but was '" + actualValue + "'");
        }
        return this;
    }
    public void printAllProductDetails() {
        System.out.println("=== Product Details ===");
        System.out.println("Name: " + getDetailsOfProduct("name"));
        System.out.println("Category: " + getDetailsOfProduct("category"));
        System.out.println("Price: " + getDetailsOfProduct("price"));
        System.out.println("Availability: " + getDetailsOfProduct("availability"));
        System.out.println("Condition: " + getDetailsOfProduct("condition"));
        System.out.println("Brand: " + getDetailsOfProduct("brand"));
        System.out.println("======================");
    }

}
