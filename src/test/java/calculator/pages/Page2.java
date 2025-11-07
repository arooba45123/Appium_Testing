package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class Page2 {
    private AndroidDriver driver;

    public Page2(AndroidDriver driver) {
        this.driver = driver;
    }

    // Buttons 
    public void press7() { driver.findElement(AppiumBy.accessibilityId("7")).click(); }
    public void press5() { driver.findElement(AppiumBy.accessibilityId("5")).click(); }
    public void press4() { driver.findElement(AppiumBy.accessibilityId("4")).click(); }
    public void pressMinus() { driver.findElement(AppiumBy.accessibilityId("minus")).click(); }
    public void pressEquals() { driver.findElement(AppiumBy.accessibilityId("equals")).click(); }

    // Result field 
    public String getResult() {
        return driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
    }
}
