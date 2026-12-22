package listeners;

import Utils.DriverManager;
import Utils.ExtentManager;
import org.openqa.selenium.*;
import org.testng.*;
import java.nio.file.*;

public class TestListener implements ITestListener {

    @Override public void onTestStart(ITestResult r) {
        ExtentManager.start(r.getName());
    }

    @Override public void onTestSuccess(ITestResult r) {
        ExtentManager.get().pass("Passed");
    }

    @Override public void onTestFailure(ITestResult r) {
        ExtentManager.get().fail(r.getThrowable());
        WebDriver d = DriverManager.getDriver();
        if (d == null) return;
        try {
            byte[] png = ((TakesScreenshot) d).getScreenshotAs(OutputType.BYTES);
            Path dir = Paths.get("screenshots");
            Files.createDirectories(dir);
            Path file = dir.resolve(r.getName() + "_" + System.currentTimeMillis() + ".png");
            Files.write(file, png);
            ExtentManager.get().addScreenCaptureFromPath(file.toAbsolutePath().toString());
        } catch (Exception e) { e.printStackTrace(); }
    }

    @Override public void onFinish(ITestContext c) { ExtentManager.flush(); }
}