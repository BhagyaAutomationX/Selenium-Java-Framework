package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentManager;

public class ReportTest {

    @Test
    public void reportDemoTest() {

        ExtentReports extent =
                ExtentManager.getReport();

        ExtentTest test =
                extent.createTest(
                        "Login Test");

        test.pass("Test Passed");

        extent.flush();
    }
}