package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.HomePage;
import apidemos.pages.ViewFlipPage;

public class ViewFlipTest extends BaseTest {

    @Test
    public void testViewFlip() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        ViewFlipPage viewFlipPage = new ViewFlipPage(driver);

        // Step 1: Go to API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click View Flip
        homePage.scrollToAndClick("View Flip");

        // Step 4: Perform flip once
        viewFlipPage.clickFlipButton();
        viewFlipPage.waitForFlipAnimation();

        // Step 5: Perform flip again
        viewFlipPage.clickFlipButton();
        viewFlipPage.waitForFlipAnimation();

        System.out.println("Test completed successfully — View Flip animations verified!");
    }
}
