
package com.saucedemo.tests;

import java.io.File;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestListener implements ITestListener {

    private ExtentReports extent;

    private ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        String reportPath = "reports/ExtentReport.html";

        File reportFolder = new File("reports");

        if (!reportFolder.exists()) {
            reportFolder.mkdirs();
        }

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(reportPath);

        sparkReporter.config().setDocumentTitle("SauceDemo Automation Report");

        sparkReporter.config().setReportName("Test Execution Results");

        extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "SauceDemo");

        extent.setSystemInfo("Automation Tool", "Selenium");

        extent.setSystemInfo("Test Framework", "TestNG");

        extent.setSystemInfo("Programming Language", "Java");
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        String screenshotPath =
                (String) result.getAttribute("screenshotPath");

        if (screenshotPath != null) {

            try {

                test.get().addScreenCaptureFromPath(screenshotPath);

            } catch (Exception e) {

                test.get().warning(
                        "Unable to attach screenshot: " + e.getMessage()
                );
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }
    }
}
