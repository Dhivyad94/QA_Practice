package base;

import Utils.DriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() { DriverManager.setDriver(new ChromeDriver()); }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { DriverManager.quit(); }

    protected WebDriver driver() { return DriverManager.getDriver(); }
}