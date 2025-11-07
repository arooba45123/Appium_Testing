package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class HideShowAnimationsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    private By showButtons = By.id("com.touchboarder.android.api.demos:id/hideGoneCB");
    private By numberedButtons = By.className("android.widget.Button");

    public HideShowAnimationsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickNumberedButtons() {
        List<WebElement> buttons = driver.findElements(numberedButtons);
        System.out.println("Total number of buttons found: " + buttons.size());

        for (int i = 0; i < buttons.size(); i++) {
            WebElement btn = buttons.get(i);
            try {
                if (btn.isDisplayed()) {
                    String buttonText = btn.getText();
                    btn.click();
                    System.out.println("Clicked on button: " + buttonText + " (Hidden now)");
                    Thread.sleep(1000);
                }
            } catch (Exception e) {
                System.out.println("Button already hidden or not clickable.");
            }
        }
    }

    public void clickShowButtons() {
        WebElement showBtn = wait.until(ExpectedConditions.elementToBeClickable(showButtons));
        showBtn.click();
        System.out.println("Clicked on 'Show Buttons' — all hidden buttons should appear again.");
    }
}
