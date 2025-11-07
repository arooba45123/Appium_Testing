package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page6;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test6 extends BaseTest {

    @Test
    public void testFactorialCalculation() {
        Page6 calculator = new Page6(driver);

        try {

            calculator.clickDigit(1);
            calculator.clickDigit(0);
            System.out.println("Entered number 10.");

           
            calculator.clickFactorial();

     
            calculator.clickEquals();
            System.out.println("Equal button clicked.");

          
            String result = calculator.getResultText();
            System.out.println("Result displayed on calculator: " + result);

            
            Assert.assertTrue(result.startsWith("3628800"), "Factorial calculation failed!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
