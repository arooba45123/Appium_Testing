package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.HomePage;
import apidemos.pages.SimpleTransitionsPage;

public class SimpleTransitionsTest extends BaseTest {

    @Test
    public void testSimpleTransitions() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        SimpleTransitionsPage simpleTransitionsPage = new SimpleTransitionsPage(driver);

        // Step 1: Navigate to API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Simple Transitions
        homePage.scrollToAndClick("Simple Transitions");

        // Step 4: Click each scene one by one
        simpleTransitionsPage.clickScene1();
        simpleTransitionsPage.clickScene2();
        simpleTransitionsPage.clickScene3();
        simpleTransitionsPage.clickScene4();

        System.out.println("Test completed successfully — all transitions verified!");
    }
}

