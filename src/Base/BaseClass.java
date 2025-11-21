package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ScreenshotUtil;

public class BaseClass {

    public  WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
    	
    	System.out.println("Running AfterMethod for test: " + result.getName());
      /*  if(ITestResult.FAILURE == result.getStatus()) {
        	System.out.println("Test Failed → Capturing Screenshot...");
            ScreenshotUtil.capture(driver, result.getName());
        }*/
      /*  if(driver != null) {
            driver.quit();
        }*/
    }
}
