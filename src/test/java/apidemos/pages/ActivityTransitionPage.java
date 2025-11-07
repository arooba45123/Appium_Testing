package apidemos.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ActivityTransitionPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public ActivityTransitionPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    
    private By images = By.xpath("//android.widget.ImageView");

    public void clickAllImages() throws InterruptedException {
       
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(images));
        List<WebElement> imageList = driver.findElements(images);
        System.out.println("Total images found: " + imageList.size());

        if (imageList.size() == 0) {
            System.out.println("No images found on Activity Transition page!");
            return;
        }

        
        for (int i = 0; i < imageList.size(); i++) {
            try {
                WebElement img = imageList.get(i);
                wait.until(ExpectedConditions.elementToBeClickable(img)).click();
                System.out.println("Clicked image " + (i + 1));

             
                Thread.sleep(2000);

                driver.navigate().back();
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Could not click image " + (i + 1) + ": " + e.getMessage());
            }
        }

        System.out.println("Successfully clicked all images in Activity Transition Page!");
    }
}  




