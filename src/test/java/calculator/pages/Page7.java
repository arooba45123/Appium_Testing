package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Page7 {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public Page7(AndroidDriver driver) {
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

    public void clickDivide() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.google.android.calculator:id/op_div")
        )).click();
        System.out.println("Divide (÷) button clicked successfully.");
    }

    public String getResultText() {
        try {
         
            return findElementById("result_final").getText();
        } catch (Exception e) {
      
            try {
                WebElement altResult = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("com.google.android.calculator:id/formula")
                ));
                return altResult.getText();
            } catch (Exception ex) {
                return "No visible result field found!";
            }
        }
    }
}

