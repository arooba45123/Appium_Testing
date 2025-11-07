package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.Page10;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test10 extends BaseTest {

    @DataProvider(name = "operationData")
    public Object[][] provideData() {
        return new Object[][]{
                {"divide", 99999, 3},
                {"multiply", 12345, 678},
                {"factorial", 10, 0},
                {"squareroot", 283798712325L, 0}
        };
    }

    @Test(dataProvider = "operationData")
    public void testCalculatorOperations(String operator, long num1, long num2) {
        Page10 calculator = new Page10(driver);

        try {
            System.out.println("\nRunning operation: " + operator.toUpperCase());

            
            calculator.performOperation(operator, num1, num2);

            
            String result = calculator.getResultText();
            System.out.println("Result displayed: " + result);

          
            Assert.assertNotEquals(result, "NoResult", "No result captured from calculator!");

            System.out.println("Test for operation '" + operator + "' passed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        } finally {
            try {
                calculator.clickClear(); 
            } catch (Exception ignored) {}
        }
    }
}

