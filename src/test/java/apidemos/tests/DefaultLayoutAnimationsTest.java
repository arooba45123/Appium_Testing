package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.DefaultLayoutAnimationsPage;
import apidemos.pages.HomePage;

public class DefaultLayoutAnimationsTest extends BaseTest {

    @Test
    public void testDefaultLayoutAnimations() {
        HomePage homePage = new HomePage(driver);
        DefaultLayoutAnimationsPage defaultLayoutPage = new DefaultLayoutAnimationsPage(driver);

        // Step 1: Click API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Default Layout Animations
        homePage.scrollToAndClick("Default Layout Animations");

        // Step 4: Click "Add Button" multiple times
        defaultLayoutPage.clickAddButton();
        defaultLayoutPage.clickAddButton();
        defaultLayoutPage.clickAddButton();

        // Step 5: Remove all created buttons
        defaultLayoutPage.removeCreatedButtons();

        System.out.println("Test completed successfully: Default Layout Animations verified!");
    }
}
