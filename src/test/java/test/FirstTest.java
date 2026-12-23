package test;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;

public class FirstTest extends BaseTest {
    @Test
    public void openYahooTitle() {
        driver().get("https://www.yahoo.com");
        Assert.assertTrue(driver().getTitle().contains("Yahoo"));
    }

    @Test
    public void openExampleTitle() {
        driver().get("https://example.com");
        Assert.assertTrue(driver().getTitle().contains("Example"));
    }

}