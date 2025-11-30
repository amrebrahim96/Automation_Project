package Bot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class BotActions {
    private WebDriver driver;
    private WaitBot waitBot;
    public BotActions(WebDriver driver){
        this.driver=driver;
        this.waitBot=new WaitBot(driver);
    }
    public void click(By locator){
        waitBot.fluentwait().until( driver ->
                {
                        try {
                            WebElement element = driver.findElement(locator);
                            new Actions(driver).scrollToElement(element).click();
                            return true;
                        } catch (Exception e) {
                            return false;
        }
                } );


    }
    public void type(By locator, String text){
        waitBot.fluentwait().until( driver ->
                {
                    try {
                        WebElement element = driver.findElement(locator);
                        element.clear();
                        element.sendKeys(text);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                } );
    }
    public String getText(By locator){
      return   waitBot.fluentwait().until( driver ->
      {
          try {
              WebElement element = driver.findElement(locator);
              new Actions(driver).scrollToElement(element);
              String msg = element.getText();
              return !msg.isEmpty() ? msg : null;
          } catch (Exception e) {
              return null ;
          }
      }
       );

    }

    public Actions ScrollToElement(By addToCartButton) {
        WebElement element = driver.findElement(addToCartButton);
        Actions actions = new Actions(driver);
        actions.scrollToElement(element).perform();
        return actions;
    }

    public void validateUrl(String expectedUrl) {

        waitBot.fluentwait().until(driver -> driver.getCurrentUrl().equals(expectedUrl));


    }


}
