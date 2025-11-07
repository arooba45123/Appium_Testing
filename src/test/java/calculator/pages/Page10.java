package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Page10 {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public Page10(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Common locator finder
    private WebElement findElementById(String id) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.google.android.calculator:id/" + id)
        ));
    }

    // Digit click
    public void clickDigit(int digit) {
        findElementById("digit_" + digit).click();
    }

    // Operators
    public void clickDivide() {
        findElementById("op_div").click();
        System.out.println("Divide (÷) button clicked.");
    }

    public void clickMultiply() {
        findElementById("op_mul").click();
        System.out.println("Multiply (×) button clicked.");
    }

    public void clickFactorial() {
        findElementById("op_fact").click();
        System.out.println("Factorial (!) button clicked.");
    }

    public void clickSquareRoot() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.google.android.calculator:id/op_sqrt")
        )).click();
        System.out.println("Square root (√) button clicked.");
    }

    public void clickEquals() {
        findElementById("eq").click();
        System.out.println("Equals (=) button clicked.");
    }

    public void clickClear() {
        findElementById("clr").click();
        System.out.println("AC (Clear) button clicked.");
    }


    public void enterNumber(long number) {
        for (char digit : String.valueOf(number).toCharArray()) {
            clickDigit(Character.getNumericValue(digit));
        }
    }

   
    public String getResultText() {
        String result = "";
        try {
            WebElement resultElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.id("com.google.android.calculator:id/result_final")
            ));
            result = resultElement.getText().trim();
        } catch (Exception e) {
            System.out.println("'result_final' not visible, checking 'result_preview'...");
            try {
                WebElement previewElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.google.android.calculator:id/result_preview")
                ));
                result = previewElement.getText().trim();
            } catch (Exception ex) {
                System.out.println("No result found on calculator screen!");
            }
        }

        if (result.isEmpty()) {
            try {
                Thread.sleep(1500);
                WebElement retryElement = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final"));
                result = retryElement.getText().trim();
            } catch (Exception ignore) {}
        }

        return result.isEmpty() ? "NoResult" : result;
    }

 
    public void performOperation(String operator, long num1, long num2) throws InterruptedException {
        switch (operator.toLowerCase()) {
            case "divide":
                enterNumber(num1);
                clickDivide();
                enterNumber(num2);
                clickEquals();
                break;

            case "multiply":
                enterNumber(num1);
                clickMultiply();
                enterNumber(num2);
                clickEquals();
                break;

            case "factorial":
                enterNumber(num1);
                clickFactorial();
                clickEquals();
                break;

            case "squareroot":
                clickSquareRoot(); 
                enterNumber(num1);
                clickEquals();
                Thread.sleep(1500); 
                break;

            default:
                System.out.println("Unknown operation: " + operator);
        }
    }
}
