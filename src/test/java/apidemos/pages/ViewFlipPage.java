package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ViewFlipPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    // Locator 
    private By flipButton = By.id("com.touchboarder.android.api.demos:id/button");

    // Constructor
    public ViewFlipPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickFlipButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(flipButton));
        button.click();
        System.out.println("Clicked on Flip button");
    }
    
    public void waitForFlipAnimation() {
        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Flip animation completed.");
    }
}
