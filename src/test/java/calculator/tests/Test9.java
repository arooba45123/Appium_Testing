package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page9;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test9 extends BaseTest {

    @DataProvider(name = "additionData")
    public Object[][] provideAdditionData() {
        return new Object[][] {
                {2, 3, "5"},
                {10, 5, "15"},
                {7, 8, "15"},
                {9, 1, "10"}
        };
    }

    @Test(dataProvider = "additionData")
    public void testAdditionWithMultipleData(int num1, int num2, String expectedResult) {
        Page9 calculator = new Page9(driver);

        try {
            System.out.println("Testing addition: " + num1 + " + " + num2);

            String result = calculator.performAddition(num1, num2);
            System.out.println("Result displayed on calculator: " + result);

            Assert.assertEquals(result, expectedResult, 
                "Addition result mismatch for " + num1 + " + " + num2);

            System.out.println("Test passed for " + num1 + " + " + num2 + " = " + expectedResult);

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
