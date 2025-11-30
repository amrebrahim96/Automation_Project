package Bot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import java.util.ArrayList;

public class WaitBot {
    private WebDriver driver;
    private WaitBot waitBot;
    public WaitBot getWaitBot(){
        if (waitBot==null){
            waitBot=new WaitBot(driver);
        }
        return waitBot;
    }

    public WaitBot(WebDriver driver) {
        this.driver = driver;

    }
    public FluentWait<WebDriver> fluentwait(){
        return new FluentWait<>(driver)

                .withTimeout(java.time.Duration.ofSeconds(10))
                .pollingEvery(java.time.Duration.ofSeconds(1))
                .ignoreAll(getexceptions());
    }
    private ArrayList<Class<? extends Exception>> getexceptions(){
        ArrayList<Class<? extends Exception >> exceptions = new ArrayList<>();
        exceptions.add(org.openqa.selenium.NoSuchElementException.class);
        exceptions.add(org.openqa.selenium.StaleElementReferenceException.class);
        exceptions.add(org.openqa.selenium.ElementNotInteractableException.class);
        exceptions.add(org.openqa.selenium.ElementClickInterceptedException.class);
return exceptions;
    }
}