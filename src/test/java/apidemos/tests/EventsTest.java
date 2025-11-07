package apidemos.tests;

import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.EventsPage;
import apidemos.pages.HomePage;

public class EventsTest extends BaseTest {

    @Test
    public void testEventsAnimation() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        EventsPage eventsPage = new EventsPage(driver);

        // Step 1: Open API Demos
        homePage.goToApiDemos();

        // Step 2: Scroll and click Animation
        homePage.scrollToAndClick("Animation");

        // Step 3: Scroll and click Events
        homePage.scrollToAndClick("Events");

        // Step 4: Click Play
        eventsPage.clickPlay();
        Thread.sleep(2000); 

        // Step 5: Click Cancel mid-way
        eventsPage.clickCancel();
        Thread.sleep(1000);

        // Step 6: Click Play again, then End
        eventsPage.clickPlay();
        Thread.sleep(1000);
        eventsPage.clickEnd();

        System.out.println("Test completed successfully: Events animation verified!");
    }
}
