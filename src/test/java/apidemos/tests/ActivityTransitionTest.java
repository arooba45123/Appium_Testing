package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.ActivityTransitionPage;
import apidemos.pages.AnimationPage;
import apidemos.pages.HomePage;

public class ActivityTransitionTest extends BaseTest {
	

    @Test
    public void testClickAllActivityTransitionImages() throws InterruptedException {
        System.out.println("Test started!");
        Thread.sleep(3000); 

        
        HomePage homePage = new HomePage(driver);
        homePage.goToAnimation();

      
        AnimationPage animationPage = new AnimationPage(driver);
        animationPage.goToActivityTransition();

        
        ActivityTransitionPage activityTransitionPage = new ActivityTransitionPage(driver);
        activityTransitionPage.clickAllImages();

        System.out.println("All Activity Transition images clicked successfully!");
        Thread.sleep(2000);
    }
}


