package org.example.components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.testng.annotations.Test;
public class ElementActions {
    WebDriver driver;
public void selectfromdropdown(By by, String value){
    WebElement dropdown=driver.findElement(by);
    dropdown.sendKeys(value);
}
    public void clearElement(By by) {
        driver.findElement(by).clear();
    }

    public void typeText(By by, String text) {
        driver.findElement(by).sendKeys(text);
    }

    public void uploadFile(By by, String filePath) {
        driver.findElement(by).sendKeys(filePath);
    }

    public void clickElement(By by) {
        driver.findElement(by).click();
    }

    public WebElement findelement(By by) {
        return driver.findElement(by);
    }

    public void NavigateTo(String url) {
        driver.navigate().to(url);
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public String getattribute(By by, String attributeName) {
        String attribute = driver.findElement(by).getAttribute(attributeName);
        System.out.println(attribute);
        return attribute;
    }

    public String getdomProperty(By by, String propertyName) {
        String proberty = driver.findElement(by).getDomProperty(propertyName);
        System.out.println(proberty);
        return proberty;
    }

}
