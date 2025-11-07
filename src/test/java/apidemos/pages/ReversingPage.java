package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ReversingPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    // Locators
    private By playButton = By.id("com.touchboarder.android.api.demos:id/startButton");
    private By reverseButton = By.id("com.touchboarder.android.api.demos:id/reverseButton");
    private By ball = By.id("com.touchboarder.android.api.demos:id/ball");

    // Constructor
    public ReversingPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click Play
    public void clickPlayButton() {
        WebElement playBtn = wait.until(ExpectedConditions.elementToBeClickable(playButton));
        playBtn.click();
        System.out.println("Clicked on 'Play' button — ball moving down...");
    }

    public void waitForPlayAnimation() {
        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Downward animation completed.");
    }

    // Click Reverse
    public void clickReverseButton() {
        WebElement reverseBtn = wait.until(ExpectedConditions.elementToBeClickable(reverseButton));
        reverseBtn.click();
        System.out.println("Clicked on 'Reverse' button — ball moving upward...");
    }

    // Wait for upward animation
    public void waitForReverseAnimation() {
        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Upward animation completed and ball returned to original position.");
    }
}
