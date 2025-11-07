package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Page8 {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public Page8(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void clickDigit(int digit) {
        driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_" + digit)).click();
    }

    // Click dot (.)
    public void clickDot() {
        driver.findElement(AppiumBy.id("com.google.android.calculator:id/dec_point")).click();
    }

    // Click plus (+)
    public void clickPlus() {
        driver.findElement(AppiumBy.accessibilityId("plus")).click();
    }

    // Click equals (=)
    public void clickEquals() {
        driver.findElement(AppiumBy.accessibilityId("equals")).click();
    }

    public void enterDecimal(String number) {
        for (char ch : number.toCharArray()) {
            if (ch == '.') {
                clickDot();
            } else if (Character.isDigit(ch)) {
                clickDigit(Character.getNumericValue(ch));
            }
        }
    }

    public String getResultText() {
        WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.google.android.calculator:id/result_final"))
        );
        return result.getText();
    }
}

