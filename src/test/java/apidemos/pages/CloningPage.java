package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CloningPage {

    private AppiumDriver driver;
    private WebDriverWait wait;

    // Constructor
    public CloningPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    private By cloningOption = By.xpath("//android.widget.TextView[@text='Cloning']");
    private By runButton = By.id("com.touchboarder.android.api.demos:id/startButton");

   
    public void openCloningPage() {
        System.out.println("Step 3: Scrolling to and opening 'Cloning'...");
        driver.findElement(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollTextIntoView(\"Cloning\")"
                )
        );
        WebElement cloning = wait.until(ExpectedConditions.elementToBeClickable(cloningOption));
        cloning.click();
        System.out.println("Opened 'Cloning' page successfully.");
    }

    public void clickRunButton() {
        System.out.println("Step 4: Waiting for 'Run' button to be clickable...");
        WebElement runBtn = wait.until(ExpectedConditions.elementToBeClickable(runButton));
        runBtn.click();
        System.out.println("'Run' button clicked — balls animation started!");
    }
}

