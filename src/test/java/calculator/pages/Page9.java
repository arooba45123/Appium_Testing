package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Page9 {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public Page9(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Helper method to find element by id
    private WebElement findElementById(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.google.android.calculator:id/" + id)
        ));
    }

    // Click digit
    public void clickDigit(int digit) {
        findElementById("digit_" + digit).click();
    }

    // Click plus
    public void clickPlus() {
        findElementById("op_add").click();
    }

    // Click equals
    public void clickEquals() {
        findElementById("eq").click();
    }

    // Get result text
    public String getResultText() {
        return findElementById("result_final").getText().trim();
    }

    public void clearCalculator() {
        try {
            WebElement clearButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.accessibilityId("clear")
            ));
            clearButton.click();
            System.out.println("Calculator cleared successfully.");
        } catch (Exception e) {
            System.out.println("Clear button not found or not visible. Continuing...");
        }
    }

    
    public String performAddition(int num1, int num2) {
        clearCalculator();

        // Enter first number
        if (num1 >= 10) {
            for (char c : String.valueOf(num1).toCharArray()) {
                clickDigit(Character.getNumericValue(c));
            }
        } else {
            clickDigit(num1);
        }

        // Click plus
        clickPlus();

        // Enter second number
        if (num2 >= 10) {
            for (char c : String.valueOf(num2).toCharArray()) {
                clickDigit(Character.getNumericValue(c));
            }
        } else {
            clickDigit(num2);
        }

        // Click equals
        clickEquals();

        // Return result
        return getResultText();
    }
}
