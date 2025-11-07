package apidemos.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import apidemos.base.BaseTest;
import apidemos.pages.AnimationPage;
import apidemos.pages.CustomEvaluatorPage;
import apidemos.pages.HomePage;

public class CustomEvaluatorTest extends BaseTest {
    private HomePage homePage;
    private AnimationPage animationPage;
    private CustomEvaluatorPage customEvaluatorPage;

    @BeforeClass
    public void setUpPages() {
        homePage = new HomePage(driver);
        animationPage = new AnimationPage(driver);
        customEvaluatorPage = new CustomEvaluatorPage(driver);
    }

    @Test
    public void testCustomEvaluator() {
        System.out.println("Test started!");
        homePage.goToApiDemos();
        homePage.scrollToAndClick("Animation");
        homePage.scrollToAndClick("Custom Evaluator");


        customEvaluatorPage.playAnimation();
        System.out.println("Test completed successfully!");
    }
}
