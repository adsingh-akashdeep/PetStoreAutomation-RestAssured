package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

public class ExtentReportManager implements ITestListener {

    private ExtentReports extent;
    private ExtentTest test;


    // Runs before test suite starts
    @Override
    public void onStart(ITestContext context) {

        String reportPath = System.getProperty("user.dir")
                + "/reports/ExtentReport.html";

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(reportPath);

        sparkReporter.config().setReportName("API Automation Report");
        sparkReporter.config().setDocumentTitle("RestAssured Execution Results");

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project", "RestAssured Framework");
        extent.setSystemInfo("Tester", "Akash");
        extent.setSystemInfo("Environment", "QA");
    }

    // Runs before each test case
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    // Runs when test passes
    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed ✅");
    }

    // Runs when test fails
    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed ❌");
        test.fail(result.getThrowable());
    }

    // Runs when test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped ⚠️");
    }

    // Runs after suite execution ends
    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // Generates final report
    }
}

