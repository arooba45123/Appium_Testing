package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page7;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test7 extends BaseTest {

    @Test
    public void testDivideByZero() {
        Page7 calculator = new Page7(driver);

        try {
            // Step 1: Enter 9
            calculator.clickDigit(9);
            System.out.println("Entered 9.");

            // Step 2: Click divide (÷)
            calculator.clickDivide();

            // Step 3: Enter 0
            calculator.clickDigit(0);
            System.out.println("Entered 0.");

            // Step 4: Click equals
            calculator.clickEquals();
            System.out.println("Equal button clicked.");

   
            String result = calculator.getResultText();
            System.out.println("Result displayed on calculator: " + result);

            Assert.assertTrue(
                    result.toLowerCase().contains("divide") ||
                    result.toLowerCase().contains("infinity") ||
                    result.toLowerCase().contains("error") ||
                    result.toLowerCase().contains("0"),
                    "Divide by zero test failed! Expected an error or infinity message, got: " + result
            );

            System.out.println("Divide by Zero test passed successfully!");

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
