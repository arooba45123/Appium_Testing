package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page1;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 extends BaseTest {

    @Test
    public void testSubtraction() {
        Page1 calc = new Page1(driver);

        calc.subtractTwoNumbers();

        String result = calc.getResult();
        System.out.println("Result: " + result);

        Assert.assertEquals(result, "2", "Subtraction result is incorrect!");
    }
}
