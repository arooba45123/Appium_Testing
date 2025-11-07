package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page5;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test5 extends BaseTest {

    @Test
    public void testDivisionOperation() {
        Page5 calculator = new Page5(driver);

        try {
            // Step 1: Click 1
            calculator.clickDigit(1);

            // Step 2: Click divide
            calculator.clickDivide();

            // Step 3: Click 4
            calculator.clickDigit(4);

            // Step 4: Click equals
            calculator.clickEquals();
            System.out.println("Equal button clicked.");

            // Step 5: Get result
            String result = calculator.getResultText();
            System.out.println("Result displayed on calculator: " + result);

            // Step 6: Assertion
            Assert.assertTrue(result.startsWith("0.25"), "Division calculation failed!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
