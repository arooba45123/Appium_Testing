package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BouncingBallsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public BouncingBallsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    private By screenArea = By.xpath("//android.view.View");

    public void performBouncing() throws InterruptedException {
        System.out.println("Performing bounce test...");
        
        WebElement screen = wait.until(ExpectedConditions.presenceOfElementLocated(screenArea));
        
       
        for (int i = 1; i <= 5; i++) {
            screen.click();
            System.out.println("Tap #" + i + " performed!");
            Thread.sleep(1000);
        }

        System.out.println("Bouncing Balls test completed successfully!");
    }
}

