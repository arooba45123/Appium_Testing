package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Page6 {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public Page6(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    } 

    private WebElement findElementById(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(                              
                AppiumBy.id("com.google.android.calculator:id/" + id)
        ));
    }

    public void clickDigit(int digit) {  
        findElementById("digit_" + digit).click();
    }

    public void clickEquals() {
        findElementById("eq").click();
    }

    public void clickFactorial() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.google.android.calculator:id/op_fact")
        )).click();
        System.out.println("Factorial (!) button clicked successfully.");
    }

    public String getResultText() {
        return findElementById("result_final").getText();
    }
}

