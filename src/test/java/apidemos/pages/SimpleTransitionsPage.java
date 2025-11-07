package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SimpleTransitionsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    // Locators 
    private By scene1 = By.xpath("//android.widget.RadioButton[@text='Scene 1']");
    private By scene2 = By.xpath("//android.widget.RadioButton[@text='Scene 2']");
    private By scene3 = By.xpath("//android.widget.RadioButton[@text='Scene 3']");
    private By scene4 = By.xpath("//android.widget.RadioButton[@text='Scene 4']");

    // Constructor
    public SimpleTransitionsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickScene1() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(scene1));
        btn.click();
        System.out.println("Clicked on Scene 1");
        waitForTransition();
    }

    public void clickScene2() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(scene2));
        btn.click();
        System.out.println("Clicked on Scene 2");
        waitForTransition();
    }

    public void clickScene3() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(scene3));
        btn.click();
        System.out.println("Clicked on Scene 3");
        waitForTransition();
    }

    public void clickScene4() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(scene4));
        btn.click();
        System.out.println("Clicked on Scene 4");
        waitForTransition();
    }

    public void waitForTransition() {
        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Transition completed.");
    }
}

