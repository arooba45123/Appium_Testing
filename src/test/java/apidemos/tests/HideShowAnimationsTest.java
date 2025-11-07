package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.HideShowAnimationsPage;
import apidemos.pages.HomePage;

public class HideShowAnimationsTest extends BaseTest {

    @Test
    public void testHideShowAnimations() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        HideShowAnimationsPage hideShowPage = new HideShowAnimationsPage(driver);

        // Step 1: Go to API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Hide-Show Animations
        homePage.scrollToAndClick("Hide-Show Animations");

        // Step 4: Click numbered buttons to hide them one by one
        hideShowPage.clickNumberedButtons();

        // Step 5: Click "Show Buttons" to display them again
        hideShowPage.clickShowButtons();

        System.out.println("Hide-Show Animations test completed successfully!");
    }
}
