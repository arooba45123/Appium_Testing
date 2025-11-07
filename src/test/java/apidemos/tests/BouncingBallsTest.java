package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.AnimationPage;
import apidemos.pages.BouncingBallsPage;
import apidemos.pages.HomePage;

public class BouncingBallsTest extends BaseTest {

    @Test
    public void testBouncingBalls() throws InterruptedException {
        System.out.println("Bouncing Balls Test Started!");

        HomePage homePage = new HomePage(driver);
        homePage.goToApiDemos();
        homePage.scrollToAndClick("Animation");

        
        AnimationPage animationPage = new AnimationPage(driver);
        animationPage.goToBouncingBalls();

     
        BouncingBallsPage bouncingBallsPage = new BouncingBallsPage(driver);
        bouncingBallsPage.performBouncing();

        System.out.println("Test finished — bouncing actions executed successfully!");
    }
}
