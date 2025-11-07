package calculator.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    protected AndroidDriver driver;

    @BeforeClass
    public void setup() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName("Infinix Hot 9 Play");
            options.setApp("C:\\Users\\DELL\\Apps\\CalculatorApp.apk.apk");
            options.setAutomationName("UiAutomator2");

            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

            System.out.println("Appium driver initialized successfully.");
        } catch (MalformedURLException e) {
            System.err.println("Invalid Appium server URL: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error starting Appium session: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Driver closed successfully.");
        }
    }

	public static AppiumDriver initializeDriver() {
		// TODO Auto-generated method stub
		return null;
	}
}
