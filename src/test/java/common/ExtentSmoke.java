package common;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentSmoke {
    public static void main(String[] args) {
        ExtentReports extent = new ExtentReports();
        ExtentSparkReporter spark =
                new ExtentSparkReporter("target/extent.html");

        extent.attachReporter(spark);

        ExtentTest test = extent.createTest("Extent Works");
        test.pass("Extent report is working fine");

        extent.flush();
    }
}
