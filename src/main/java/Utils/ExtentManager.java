package Utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static final ExtentReports extent = create();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    private static ExtentReports create() {
        ExtentReports e = new ExtentReports();
        e.attachReporter(new ExtentSparkReporter("reports/report.html"));
        return e;
    }
    public static void start(String name) { test.set(extent.createTest(name)); }
    public static ExtentTest get()        { return test.get(); }
    public static void flush()            { extent.flush(); }
}