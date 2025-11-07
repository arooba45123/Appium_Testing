package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.HomePage;
import apidemos.pages.ReversingPage;

public class ReversingTest extends BaseTest {

    @Test
    public void testReversingAnimation() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        ReversingPage reversingPage = new ReversingPage(driver);

        // Step 1: Navigate to API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Reversing
        homePage.scrollToAndClick("Reversing");

        // Step 4: Click 'Play' and wait for animation
        reversingPage.clickPlayButton();
        reversingPage.waitForPlayAnimation();

        // Step 5: Click 'Reverse' and wait for animation
        reversingPage.clickReverseButton();
        reversingPage.waitForReverseAnimation();

        System.out.println("Test completed successfully — verified play and reverse animations!");
    }
}
