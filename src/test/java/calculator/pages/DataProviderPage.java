package calculator.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DataProviderPage {
	
	private AndroidDriver driver;
	private WebDriverWait wait;

	public DataProviderPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	 private WebElement findElementById(String id) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                AppiumBy.id("com.google.android.calculator:id/" + id)
	        ));
	    }

	    public void clickDigit(int digit) {
	        findElementById("digit_" + digit).click();
	    }

	    public void clickPlus() {
	        findElementById("op_add").click();
	    }

	    public void clickEquals() {
	        findElementById("eq").click();
	    }

	    public void clickClear() {
	        findElementById("clr").click();
	    }

	    public String getResultText() {
	        return findElementById("result_final").getText();
	    }
	}
	
	
	
	
	
	
	

