package apidemos.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AnimationPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public AnimationPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); 
    }

    private By activityTransitionOption = By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Activity Transition']");

    public void goToActivityTransition() {
        
        driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true)).scrollTextIntoView(\"Activity Transition\")"
        ));

        WebElement transition = wait.until(ExpectedConditions.elementToBeClickable(activityTransitionOption));
        transition.click();
        System.out.println("Navigated to 'Activity Transition' page from Animation Page.");
    }
    private By bouncingBallsOption = By.xpath("//android.widget.TextView[@text='Bouncing Balls']");

    public void goToBouncingBalls() {
        WebElement balls = wait.until(ExpectedConditions.elementToBeClickable(bouncingBallsOption));
        balls.click();
        System.out.println("Navigated to 'Bouncing Balls' page from Animation Page.");
    }

    
    
    
}
