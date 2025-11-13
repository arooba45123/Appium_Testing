package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.GroupsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GroupsTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void testAddition() {
        GroupsPage calc = new GroupsPage(driver);
        calc.clickDigit(2);
        calc.clickPlus();
        calc.clickDigit(3);
        calc.clickEquals();
        String result = calc.getResultText();
        System.out.println("Addition Result: " + result);
        Assert.assertEquals(result, "5", "Addition failed!");
        calc.clickClear();
    }

    @Test(groups = {"regression"})
    public void testSubtraction() {
        GroupsPage calc = new GroupsPage(driver);
        calc.clickDigit(9);
        calc.clickMinus();
        calc.clickDigit(4);
        calc.clickEquals();
        String result = calc.getResultText();
        System.out.println("Subtraction Result: " + result);
        Assert.assertEquals(result, "5", "Subtraction failed!");
        calc.clickClear();
    }

    @Test(groups = {"smoke", "regression"})
    public void testMultiplication() {
        GroupsPage calc = new GroupsPage(driver);
        calc.clickDigit(6);
        calc.clickMultiply();
        calc.clickDigit(5);
        calc.clickEquals();
        String result = calc.getResultText();
        System.out.println("Multiplication Result: " + result);
        Assert.assertEquals(result, "30", "Multiplication failed!");
        calc.clickClear();
    }

    @Test(groups = {"regression"})
    public void testDivision() {
        GroupsPage calc = new GroupsPage(driver);
        calc.clickDigit(8);
        calc.clickDivide();
        calc.clickDigit(2);
        calc.clickEquals();
        String result = calc.getResultText();
        System.out.println("Division Result: " + result);
        Assert.assertEquals(result, "4", "Division failed!");
        calc.clickClear();
    }
}
