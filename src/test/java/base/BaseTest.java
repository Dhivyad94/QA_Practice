package base;

import Utils.DriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        DriverManager.setDriver(new ChromeDriver(options));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { DriverManager.quit(); }

    protected WebDriver driver() { return DriverManager.getDriver(); }
}