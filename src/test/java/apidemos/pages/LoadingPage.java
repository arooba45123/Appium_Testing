package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoadingPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    private By runButton = By.id("com.touchboarder.android.api.demos:id/startButton");
    private By animatedBall = By.id("com.touchboarder.android.api.demos:id/ball");

    public LoadingPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickRunButton() {
        WebElement runBtn = wait.until(ExpectedConditions.elementToBeClickable(runButton));
        runBtn.click();
        System.out.println("Clicked on 'Run' button to start the animation.");
    }

    public void waitForAnimationToComplete() {
        try {
            System.out.println("Waiting for the animation to play...");
            Thread.sleep(4000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

       
        wait.until(ExpectedConditions.elementToBeClickable(runButton));
        System.out.println("Animation finished and 'Run' button is active again.");
    }
}
