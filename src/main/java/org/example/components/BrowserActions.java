package org.example.components;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
//import org.testng.annotations.Test;
public class BrowserActions {
    WebDriver driver;

    public void NavigateTo(String url) {
        driver.navigate().to(url);
    }

    public void Forward() {
        driver.navigate().forward();
    }

    public void Back() {
        driver.navigate().back();
    }

    public void refresh() {
        driver.navigate().refresh();
    }

    public void Maximise() {
        driver.manage().window().maximize();
    }

    public void Minimise() {
        driver.manage().window().minimize();
    }

    public void SetPosition(int x, int y) {
        driver.manage().window().setPosition(new Point(x, y));
    }

    public void setsize
            (int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    public void fullscreen() {
        driver.manage().window().fullscreen();
    }

    public void getlink() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
    }

    public void gettitle() {
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
    }

    public void getpagesource() {
        String pageSource = driver.getPageSource();
        System.out.println("Page Source: " + pageSource);
    }

    public void getwindowhandle() {
        String windowHandle = driver.getWindowHandle();
        System.out.println("Window Handle: " + windowHandle);

    }

    public void switchwindow(String handle) {
        driver.switchTo().window(handle);
    }

    public void quitbrowser() {
        driver.quit();
    }

    public void closebrowser() {
        driver.close();
    }
}
