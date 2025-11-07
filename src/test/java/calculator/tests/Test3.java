package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page3;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test3 extends BaseTest {

    @Test
    public void testPercentageCalculation() {
        Page3 calculator = new Page3(driver);

        // Perform 200 × 10%
        calculator.clickDigit(2);
        calculator.clickDigit(0);
        calculator.clickDigit(0);
        calculator.clickMultiply();
        calculator.clickDigit(1);
        calculator.clickDigit(0);
        calculator.clickPercent();
        calculator.clickEquals();

       
        String result = calculator.getResultText();
        System.out.println("Result displayed on calculator: " + result);

        
        Assert.assertEquals(result, "20", "Percentage calculation failed!");
    }
}
