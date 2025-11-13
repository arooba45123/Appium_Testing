package calculator.tests;

import calculator.base.BaseTest;
import calculator.pages.DataProviderPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class DataProviderTest extends BaseTest {

    private DataProviderPage calc;

    @DataProvider(name = "xmlData")
    public Object[][] getDataFromXml() {
      
        return new Object[][]{
                {"1", "2", "3"}
        };
    }

    @Parameters({"firstNumber", "secondNumber", "expectedResult"})
    @Test(dataProvider = "xmlData")
    public void testAddition(String firstNumber, String secondNumber, String expectedResult) {
        calc = new DataProviderPage(driver);

        // Perform addition using data
        for (char c : firstNumber.toCharArray()) {
            calc.clickDigit(Character.getNumericValue(c));
        }
        calc.clickPlus();
        for (char c : secondNumber.toCharArray()) {
            calc.clickDigit(Character.getNumericValue(c));
        }
        calc.clickEquals();

      
        String actualResult = calc.getResultText();
        System.out.println("Expected: " + expectedResult + " | Actual: " + actualResult);
        Assert.assertEquals(actualResult, expectedResult, "Addition test failed!");

        calc.clickClear();
    }
}
