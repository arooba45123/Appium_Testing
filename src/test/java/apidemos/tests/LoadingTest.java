package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.HomePage;
import apidemos.pages.LoadingPage;

public class LoadingTest extends BaseTest {

    @Test
    public void testLoadingElementAnimation() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        LoadingPage loadingElementPage = new LoadingPage(driver);

        // Step 1: Navigate to API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Loading
        homePage.scrollToAndClick("Loading");

        // Step 4: Click 'Run' button
        loadingElementPage.clickRunButton();

        // Step 5: Wait for animation to finish
        loadingElementPage.waitForAnimationToComplete();

        System.out.println("Test successfully completed — ball animation verified!");
    }
}

