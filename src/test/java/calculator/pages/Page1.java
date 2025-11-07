package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class Page1 {

    private AndroidDriver driver;

    // Constructor
    public Page1(AndroidDriver driver) {
        this.driver = driver;
    }

    // Locators
    private WebElement btn5() { return driver.findElement(AppiumBy.accessibilityId("5")); }
    private WebElement btn3(){ return driver.findElement(AppiumBy.accessibilityId("3")); }
    private WebElement btnMinus() { return driver.findElement(AppiumBy.accessibilityId("minus")); }
    private WebElement btnEqual() { return driver.findElement(AppiumBy.accessibilityId("equals")); }
    private WebElement resultField() { return driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")); }

    // Actions
    public void subtractTwoNumbers() {
        btn5().click();
        btnMinus().click();
        btn3().click();
        btnEqual().click();
    }

    public String getResult() {
        return resultField().getText();
    }
}
