package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page4;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test4 extends BaseTest {

    @Test
    public void testSquareRootCalculation() {
        Page4 calculator = new Page4(driver);

        try {
       
            calculator.clickSquareRoot();

          
            int[] digits = {2, 8, 3, 7, 9, 8, 7, 1, 2, 3, 2, 5};
            for (int digit : digits) {
                calculator.clickDigit(digit);
            }

           
            calculator.clickEquals();
            System.out.println("Equal button clicked.");

          
            String result = calculator.getResultText();
            System.out.println("Result displayed on calculator: " + result);

   
            Assert.assertTrue(result.startsWith("532727"), "Square root calculation failed!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}

