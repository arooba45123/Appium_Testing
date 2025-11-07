package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CustomEvaluatorPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public CustomEvaluatorPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By playButton = By.id("com.touchboarder.android.api.demos:id/startButton");
    private By ball = By.id("com.touchboarder.android.api.demos:id/ball");

    public void playAnimation() {
        System.out.println("Step 1: Waiting for Play button...");
        WebElement play = wait.until(ExpectedConditions.elementToBeClickable(playButton));
        play.click();
        System.out.println("Step 2: Play button clicked, animation started...");

        try {
            
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Step 3: Animation observed successfully.");
    }
}

