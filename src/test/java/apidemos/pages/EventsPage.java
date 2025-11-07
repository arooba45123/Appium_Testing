package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class EventsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    private By playButton = By.id("com.touchboarder.android.api.demos:id/startButton");
    private By cancelButton = By.id("com.touchboarder.android.api.demos:id/cancelButton");
    private By endButton = By.id("com.touchboarder.android.api.demos:id/endButton");

    public EventsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickPlay() {
        WebElement play = wait.until(ExpectedConditions.elementToBeClickable(playButton));
        play.click();
        System.out.println("Clicked on Play button.");
    }

    public void clickCancel() {
        WebElement cancel = wait.until(ExpectedConditions.elementToBeClickable(cancelButton));
        cancel.click();
        System.out.println("Clicked on Cancel button to stop animation.");
    }

    public void clickEnd() {
        WebElement end = wait.until(ExpectedConditions.elementToBeClickable(endButton));
        end.click();
        System.out.println("Clicked on End button to immediately finish animation.");
    }
}
