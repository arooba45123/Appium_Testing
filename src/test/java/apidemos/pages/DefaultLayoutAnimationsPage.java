package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class DefaultLayoutAnimationsPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    private By addButton = By.id("com.touchboarder.android.api.demos:id/addNewButton");
    private By createdButtons = By.xpath("//android.widget.Button[@text!='Add Button']");

    public DefaultLayoutAnimationsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAddButton() {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
        addBtn.click();
        System.out.println("Clicked 'Add Button' to create new buttons.");
    }

    public void removeCreatedButtons() {
        List<WebElement> buttons = driver.findElements(createdButtons);
        for (WebElement btn : buttons) {
            System.out.println("Removing button: " + btn.getText());
            btn.click();
        }
    }
}
