package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.PriorityPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PriorityTest extends BaseTest {

    @Test(priority = 1)
    public void testAddition() {
        PriorityPage calc = new PriorityPage(driver);
        calc.clickDigit(2);
        calc.clickPlus();
        calc.clickDigit(3);
        calc.clickEquals();

        String result = calc.getResultText();
        System.out.println("Addition Result: " + result);
        Assert.assertEquals(result, "5", "Addition failed!");
        calc.clickClear();
    }

    @Test(priority = 2)
    public void testSubtraction() {
        PriorityPage calc = new PriorityPage(driver);
        calc.clickDigit(9);
        calc.clickMinus();
        calc.clickDigit(4);
        calc.clickEquals();

        String result = calc.getResultText();
        System.out.println("Subtraction Result: " + result);
        Assert.assertEquals(result, "5", "Subtraction failed!");
        calc.clickClear();
    }

    @Test(priority = 3)
    public void testMultiplication() {
        PriorityPage calc = new PriorityPage(driver);
        calc.clickDigit(6);
        calc.clickMultiply();
        calc.clickDigit(5);
        calc.clickEquals();

        String result = calc.getResultText();
        System.out.println("Multiplication Result: " + result);
        Assert.assertEquals(result, "30", "Multiplication failed!");
        calc.clickClear();
    }

    @Test(priority = 4)
    public void testSquareRoot() {
        PriorityPage calc = new PriorityPage(driver);
        calc.clickSquareRoot();
        calc.clickDigit(9);
        calc.clickEquals();

        String result = calc.getResultText();
        System.out.println("Square Root Result: " + result);
        Assert.assertEquals(result, "3", "Square root failed!");
        calc.clickClear();
    }
}


