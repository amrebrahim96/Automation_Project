package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    //Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;

}
//Locators
    private final By proceedToCheckoutButton = By.xpath("//a[@class='btn btn-default check_out']");
    private final By subscribeEmailInput = By.id("susbscribe_email");
    private final By subscribeButton = By.id("subscribe");
    private final By successMessage = By.cssSelector("div.alert-success");

    //Dinamic locators
    public By prouctNameInCart(String productName) {
        return By.xpath("(//h4 //a [.='" + productName + "'])[1]");
    }
    private By productPriceInCart(String productName) {
        return By.xpath("//tr[td[@class='cart_description']//a[text()='" + productName + "']]//td[@class='cart_price']/p");
    }

    private By productQuantityInCart(String productName) {
        return By.xpath("//tr[td[@class='cart_description']//a[text()='" + productName + "']]//td[@class='cart_quantity']//input");
    }

    private By productTotalPriceInCart(String productName) {
        return By.xpath("//tr[td[@class='cart_description']//a[text()='" + productName + "']]//td[@class='cart_total']/p");
    }

    private By removeProductButtonInCart(String productName) {
        return By.xpath("//tr[td[@class='cart_description']//a[text()='" + productName + "']]//td[@class='cart_delete']/a");
    }

    //Actions
    public void proceedToCheckout() {
        driver.findElement(proceedToCheckoutButton).click();
    }
    public List<WebElement> getCartProducts() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(prouctNameInCart("")
        ));
    }

    public boolean isCartEmpty() {
        return getCartProducts().isEmpty();
    }
    public CartPage subscribeToNewsletter(String email) {
        driver.findElement(subscribeEmailInput).sendKeys(email);
        driver.findElement(subscribeButton).click();
        return this;
    }
    public String getSubscriptionSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
    public String getProductDetailInCart(String productName, String detail) {
        return switch (detail.toLowerCase()) {
            case "name" -> driver.findElement(prouctNameInCart(productName)).getText();
            case "price" -> driver.findElement(productPriceInCart(productName)).getText();
            case "quantity" -> driver.findElement(productQuantityInCart(productName)).getText();
            case "total price" -> driver.findElement(productTotalPriceInCart(productName)).getText();
            default -> throw new IllegalArgumentException("Invalid detail: " + detail);
        };
    }
    public CartPage removeProductFromCart(String productName) {
        driver.findElement(removeProductButtonInCart(productName)).click();
        return this;
    }
    public Object increaseProductQuantityInCart(String productName, int i) {
        for (int count = 1; count < i; count++) {
            driver.findElement(productQuantityInCart(productName)).click();
        }
        return this;
    }
    //Validations
    public CartPage verifyProductDetailInCartEquals(String productName, String detail, String expectedValue) {
        String actualValue = getProductDetailInCart(productName, detail);
        if (!actualValue.equals(expectedValue)) {
            throw new AssertionError("Expected " + detail + " of product '" + productName + "' to be '" + expectedValue + "' but was '" + actualValue + "'");
        }
        return this;
    }
    public CartPage verifySubscriptionSuccessMessageEquals(String expectedMessage) {
        String actualMessage = getSubscriptionSuccessMessage();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Expected subscription success message to be '" + expectedMessage + "' but was '" + actualMessage + "'");
        }
        return this;
    }
    public void printAllProductDetailsInCart(String productName) {
        System.out.println("=== Product Details in Cart ===");
        System.out.println("Name: " + getProductDetailInCart(productName, "name"));
        System.out.println("Price: " + getProductDetailInCart(productName, "price"));
        System.out.println("Quantity: " + getProductDetailInCart(productName, "quantity"));
        System.out.println("Total Price: " + getProductDetailInCart(productName, "total price"));
        System.out.println("===============================");
    }
    public CartPage printAllProductDetailsInCart() {
        // This method can be expanded to print details of all products in the cart
        System.out.println("Printing details of all products in the cart is not implemented yet.");
        return this;
    }
    public void validateProductNotInCart(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        wait.until(driver -> driver.findElements(prouctNameInCart(productName)).isEmpty());
        boolean isPresent = driver.findElements(prouctNameInCart(productName)).size() > 0;
        if (isPresent) {
            throw new AssertionError("Product '" + productName + "' is still present in the cart.");
        }
    }
    public void validateProductQuantityInCart(String productName, String expectedQuantity) {
        String actualQuantity = getProductDetailInCart(productName, "quantity");
        if (!actualQuantity.equals(expectedQuantity)) {
            throw new AssertionError("Expected quantity of product '" + productName + "' to be '" + expectedQuantity + "' but was '" + actualQuantity + "'");
        }
    }


}
