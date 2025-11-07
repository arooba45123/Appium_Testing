package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page8;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test8 extends BaseTest {

    @Test
    public void testLongDecimalAddition() {
        Page8 calculator = new Page8(driver);

        try {
            // Step 1: Enter first number 0.333333333
            calculator.enterDecimal("0.333333333");
            System.out.println("Entered first decimal number: 0.333333333");

            // Step 2: Click plus (+)
            calculator.clickPlus();
            System.out.println("Clicked plus button.");

            // Step 3: Enter second number 0.666666666
            calculator.enterDecimal("0.666666666");
            System.out.println("Entered second decimal number: 0.666666666");

            // Step 4: Click equals (=)
            calculator.clickEquals();
            System.out.println("Clicked equals button.");

            // Step 5: Get result
            String result = calculator.getResultText();
            System.out.println("Result displayed on calculator: " + result);

 
            boolean isApproxOne = result.equals("1") || result.startsWith("0.999");
            Assert.assertTrue(isApproxOne,
                    "Long decimal addition test failed! Expected ≈ 1 but got: " + result);

            System.out.println("Long decimal addition test passed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Driver closed successfully after test completion.");
            }
        }
    }
}
