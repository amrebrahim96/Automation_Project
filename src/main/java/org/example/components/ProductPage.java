package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

//
public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    //    //Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    // Locators
    private final By searchProductField = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By allProductsHeader = By.cssSelector(".title.text-center");
    private final By itemAddedLabel = By.cssSelector(".modal-body p");
    private final By viewCartButton = By.cssSelector("p > [href='/view_cart']");
    private final By continueShoppingButton = By.cssSelector(".modal-footer > button");
    private final By firstProductViewButton = By.cssSelector("[href='/product_details/1']");
    public final By addToCartButton = By.cssSelector("[data-product-id=\"1\"]");
    private final By categoriesTitle = By.xpath("//h2[contains(text(),'Category')]");
    private final By categoryHeader = By.cssSelector(".title.text-center");
    private final By brandsSection = By.xpath("//h2[text()='Brands']");
    private final String brandLink = "//div[@class='brands_products']//a[contains(.,'%s')]";
    private final By productList = By.cssSelector(".features_items .col-sm-4");
    private final By productsButton = By.xpath("//a[@href='/products']");
    // Dynamic Locators
    private By productName(String name) {
        return By.xpath("//div[@class='overlay-content']/p[.='" + name + "']");
    }

    private By productPrice(String name) {
        return By.xpath("//div[@class='productinfo text-center']/h2[preceding-sibling::p[.='" + name + "']]");
    }

    private By viewProductButtonByName(String name) {
        return By.xpath("//div[@class='productinfo text-center']/a[@href='/product_details/" + name + "']");
    }
    private By categoryName(String name) {
        return By.xpath("//a[@data-parent='#accordian' and @href='#" + name + "']");
    }
    private By subCategoryName(String category, String subCategory) {
        return By.xpath("//div[@id='" + category + "']//a[contains(text(),'" + subCategory + "')]");
    }

    //Actions
    public ProductPage clickBrand(String brandName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By brandLocator = By.xpath(String.format(brandLink, brandName));
        WebElement brandElement = wait.until(ExpectedConditions.presenceOfElementLocated(brandLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(brandElement).perform();
        wait.until(ExpectedConditions.elementToBeClickable(brandElement)).click();
        return this;
    }
    public ProductPage clickCategory(String category) {
        driver.findElement(categoryName(category)).click();
        return this;
    }

    public ProductPage clickProducts() {
        driver.findElement(productsButton).click();
        return new ProductPage(driver);
    }

    public ProductPage clickSubCategory(String category, String subCategory) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement sub = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='" + category + "']//a[contains(text(),'" + subCategory + "')]")
        ));
        sub.click();
        return this;
    }
    public void searchProduct(String productName) {
        driver.findElement(searchProductField).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    // Validations
    public boolean isCategoriesVisible() {
        return driver.findElement(categoriesTitle).isDisplayed();
    }

    public ProductPage enterSearchProduct(String productName) {
        driver.findElement(searchProductField).sendKeys(productName);
        driver.findElement(searchButton).click();
        return this;
    }

    public ProductPage hoverOverProduct(String productName) {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(productName(productName))).perform();

        return this;
    }

    public ProductPage clickContinueShoppingButton() {
        driver.findElement(continueShoppingButton).click();
        return this;
    }
    public ProductPage clickaddToCartButton() {
        driver.findElement(addToCartButton).click();
        return this;
    }
    public ProductPage ClickViewCartButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton));
        driver.findElement(viewCartButton).click();
        return this;
    }
    public List<WebElement> getAllSearchedProducts() {
        return driver.findElements(productList);
    }
    public void addAllProductsToCart() {
        List<WebElement> products = getAllSearchedProducts();
        for (WebElement product : products) {
            WebElement addToCartBtn = product.findElement(By.xpath(".//a[contains(text(),'Add to cart')]"));

            actions.moveToElement(addToCartBtn).click().perform();
            // Close modal if it appears
            try {
                wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton)).click();
            } catch (Exception ignored) {}
        }
    }

    //Validation
    public boolean isItemAddedLabelDisplayed() {
        return driver.findElement(itemAddedLabel).isDisplayed();
    }

    public boolean isSearchedProductsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeader)).isDisplayed();
    }


    public void hover(String name) {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(categoryName(name))).perform();
    }
    public String getCategoryHeaderText() {
        return driver.findElement(categoryHeader).getText().trim();
    }
    public boolean isBrandsVisible() {
        return driver.findElement(brandsSection).isDisplayed();
    }
    public boolean areProductsVisible() {
        return driver.findElements(productList).size() > 0;
    }
    public boolean isBrandPageOpened(String brandName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            return wait.until(ExpectedConditions.urlContains("/brand_products/" + brandName));
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
    public  boolean isAllProductsPageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeader)).isDisplayed();
    }
    public boolean isItemExistInCart(String productName) {
        return driver.findElements(productName(productName)).size() > 0;
    }
}