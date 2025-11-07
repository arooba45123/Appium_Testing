package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page2;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test2 extends BaseTest {

    @Test
    public void testSubtraction() {
        Page2 calc = new Page2(driver);

        // Perform 75 - 4
        calc.press7();
        calc.press5();
        calc.pressMinus();
        calc.press4();
        calc.pressEquals();

        // Get and verify result
        String result = calc.getResult();
        System.out.println("Result of 75 - 4 is: " + result);
        Assert.assertEquals(result, "71", "Subtraction result is incorrect!");
    }
}
