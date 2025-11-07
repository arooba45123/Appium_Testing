package apidemos.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By apiDemosOption = By.xpath("//android.widget.TextView[@text='API Demos']");

    public void goToApiDemos() {
        WebElement apiDemos = wait.until(ExpectedConditions.elementToBeClickable(apiDemosOption));
        apiDemos.click();
        System.out.println("Step 1: Clicked on 'API Demos'.");
    }

    public void scrollToAndClick(String text) {
        System.out.println("Step 2: Scrolling to find '" + text + "'...");
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollTextIntoView(\"" + text + "\")"
                )
        ).click();
        System.out.println("Clicked on '" + text + "'.");
    }
    public void goToAnimation() {
        scrollToAndClick("Animation");
    }

}
