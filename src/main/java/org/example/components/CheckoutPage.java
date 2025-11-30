package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;

    //Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    //Place order locators
    private final By placeOrderButton = By.xpath("*//a[.='Place Order']");
    private final By wrightCommentField = By.name("message");
    private final By NameOfCard = By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By CVCNumber = By.name("cvc");
    private final By expiryMonth = By.name("expiry_month");
    private final By expiryYear = By.name("expiry_year");
    private final By payAndConfirmButton = By.id("submit");
    private final By paymentSuccessMessage = By.cssSelector("h2 > b");
    private final By downloadInvoiceButton = By.xpath("//a[.='Download Invoice']");
    //Delivery Address Locators
    private final By deliveryName = By.xpath("//ul[@id='address_delivery']/li[@class='address_firstname address_lastname']");
    private final By deliverycompanyName = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][1]");
    private final By deliveryaddressOne = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][2]");
    private final By deliveryaddressTwo = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][3]");
    private final By deliverycityStateZip = By.xpath("//ul[@id='address_delivery']/li[@class='address_city address_state_name address_postcode']");
    private final By deliverycountryName = By.xpath("//ul[@id='address_delivery']/li[@class='address_country_name']");
    private final By deliverymobileNumber = By.xpath("//ul[@id='address_delivery']/li[@class='address_phone']");
    //Billing Address locator
    private final By billingName = By.xpath("//ul[@id='address_invoice']/li[@class='address_firstname address_lastname']");
    private final By billingcompanyName = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][1]");
    private final By billingaddressOne = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][2]");
    private final By billingaddressTwo = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][3]");
    private final By billingcityStateZip = By.xpath("//ul[@id='address_invoice']/li[@class='address_city address_state_name address_postcode']");
    private final By billingcountryName = By.xpath("//ul[@id='address_invoice']/li[@class='address_country_name']");
    private final By billingmobileNumber = By.xpath("//ul[@id='address_invoice']/li[@class='address_phone']");
private final By deletedAccountMessage = By.xpath("//h2[.='Account Deleted!']");
private final By continueAfterDeleted = By.xpath("//a[.='Continue']");
    private final By loginRegisterButton =
            By.xpath("//*[contains(@class,'modal-content')]//u");
    //Actions
    public void clickLoginRegisterButton() {
        driver.findElement(loginRegisterButton).click();
    }
    public void clickDownloadInvoiceButton() {
        driver.findElement(downloadInvoiceButton).click();
    }
    public String getDeliveryAddressDetail(String detail) {
        return switch (detail.toLowerCase()) {
            case "name" -> driver.findElement(deliveryName).getText();
            case "company" -> driver.findElement(deliverycompanyName).getText();
            case "address one" -> driver.findElement(deliveryaddressOne).getText();
            case "address two" -> driver.findElement(deliveryaddressTwo).getText();
            case "city state zip" -> driver.findElement(deliverycityStateZip).getText();
            case "country" -> driver.findElement(deliverycountryName).getText();
            case "mobile" -> driver.findElement(deliverymobileNumber).getText();
            default -> throw new IllegalArgumentException("Invalid detail: " + detail);
        };
    }
    public void clickPayAndConfirmButton() {
        driver.findElement(payAndConfirmButton).click();
    }

    public CheckoutPage fillCardData(String name, String cardNum, String cvc, String month, String year) {

        driver.findElement(NameOfCard).sendKeys(name);
        driver.findElement(cardNumber).sendKeys(cardNum);
        driver.findElement(CVCNumber).sendKeys(cvc);
        driver.findElement(expiryMonth).sendKeys(month);
        driver.findElement(expiryYear).sendKeys(year);

        return this;
    }
    public void clickContinueAfterDeleted() {
        driver.findElement(continueAfterDeleted).click();
    }
public void clickPlaceOrder() {
    driver.findElement(placeOrderButton).click();
}
    public CheckoutPage verifyBillingAddressIsDifferentFromDeliveryAddress() {
        String[] details = {"name", "company", "address one", "address two", "city state zip", "country", "mobile"};
        for (String detail : details) {
            String deliveryDetail = getDeliveryAddressDetail(detail);
            String billingDetail;
            switch (detail.toLowerCase()) {
                case "name" -> billingDetail = driver.findElement(billingName).getText();
                case "company" -> billingDetail = driver.findElement(billingcompanyName).getText();
                case "address one" -> billingDetail = driver.findElement(billingaddressOne).getText();
                case "address two" -> billingDetail = driver.findElement(billingaddressTwo).getText();
                case "city state zip" -> billingDetail = driver.findElement(billingcityStateZip).getText();
                case "country" -> billingDetail = driver.findElement(billingcountryName).getText();
                case "mobile" -> billingDetail = driver.findElement(billingmobileNumber).getText();
                default -> throw new IllegalArgumentException("Invalid detail: " + detail);
            }
            if (deliveryDetail.equals(billingDetail)) {
                throw new AssertionError("Billing " + detail + " matches delivery " + detail);
            }
        }
        return this;
    }
    public void wrightComment(String comment) {
        driver.findElement(wrightCommentField).sendKeys(comment);
    }
    public void  clickPlaceOrderButton() {
        driver.findElement(placeOrderButton).click();
    }
    //validations
    public CheckoutPage validateBillingAddressNotSameAsDeliveryAddress() {
        if (driver.findElement(billingName).getText().equals(driver.findElement(deliveryName).getText())) {
            throw new AssertionError("Billing name matches delivery name");
        }
        if (driver.findElement(billingcompanyName).getText().equals(driver.findElement(deliverycompanyName).getText())) {
            throw new AssertionError("Billing company matches delivery company");
        }
        if (driver.findElement(billingaddressOne).getText().equals(driver.findElement(deliveryaddressOne).getText())) {
            throw new AssertionError("Billing address one matches delivery address one");
        }
        if (driver.findElement(billingaddressTwo).getText().equals(driver.findElement(deliveryaddressTwo).getText())) {
            throw new AssertionError("Billing address two matches delivery address two");
        }
        if (driver.findElement(billingcityStateZip).getText().equals(driver.findElement(deliverycityStateZip).getText())) {
            throw new AssertionError("Billing city state zip matches delivery city state zip");
        }
        if (driver.findElement(billingcountryName).getText().equals(driver.findElement(deliverycountryName).getText())) {
            throw new AssertionError("Billing country matches delivery country");
        }
        if (driver.findElement(billingmobileNumber).getText().equals(driver.findElement(deliverymobileNumber).getText())) {
            throw new AssertionError("Billing mobile matches delivery mobile");
        }
        return this;
    }

    public void checkOrderSuccessMsg() {
        String expectedMessage = "ORDER PLACED!";
        String actualMessage = driver.findElement(paymentSuccessMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Order success message mismatch. Expected: " + expectedMessage + ", but got: " + actualMessage);
        }
    }
    public void checkDeletedAccountMsg() {
        String expectedMessage = "ACCOUNT DELETED!";
        String actualMessage = driver.findElement(deletedAccountMessage).getText();
        if (!actualMessage.equals(expectedMessage)) {
            throw new AssertionError("Deleted account message mismatch. Expected: " + expectedMessage + ", but got: " + actualMessage);
        }
    }
    public CheckoutPage verifyDeliveryAddressTheSameBillingAddress() {
        String[] details = {"name", "company", "address one", "address two", "city state zip", "country", "mobile"};
        for (String detail : details) {
            String deliveryDetail = getDeliveryAddressDetail(detail);
            String billingDetail;
            switch (detail.toLowerCase()) {
                case "name" -> billingDetail = driver.findElement(billingName).getText();
                case "company" -> billingDetail = driver.findElement(billingcompanyName).getText();
                case "address one" -> billingDetail = driver.findElement(billingaddressOne).getText();
                case "address two" -> billingDetail = driver.findElement(billingaddressTwo).getText();
                case "city state zip" -> billingDetail = driver.findElement(billingcityStateZip).getText();
                case "country" -> billingDetail = driver.findElement(billingcountryName).getText();
                case "mobile" -> billingDetail = driver.findElement(billingmobileNumber).getText();
                default -> throw new IllegalArgumentException("Invalid detail: " + detail);
            }
            if (!deliveryDetail.equals(billingDetail)) {
                throw new AssertionError("Delivery " + detail + " does not match billing " + detail);
            }
        }
        return this;

    }
}



