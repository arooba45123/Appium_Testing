package apidemos.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.CloningPage;
import apidemos.pages.HomePage;

public class CloningTest extends BaseTest {

    private HomePage homePage;
    private CloningPage cloningPage;

    @BeforeClass
    public void setUpPages() {
    
        homePage = new HomePage(driver);
        cloningPage = new CloningPage(driver);
        System.out.println("Pages initialized successfully!");
    }

    @Test
    public void testCloningAnimation() {
        System.out.println("Test started: Cloning Animation");

        // Step 1: Go to API Demos
        homePage.goToApiDemos();

        // Step 2: Open Animation section
        homePage.scrollToAndClick("Animation");

        // Step 3: Go to Cloning
        cloningPage.openCloningPage();

        // Step 4: Click on Run button
        cloningPage.clickRunButton();

        // Step 5: Wait for the animation to finish
        try {
            Thread.sleep(5000);
            System.out.println("Animation playing for 5 seconds...");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Cloning animation test completed successfully!");
    }
}
