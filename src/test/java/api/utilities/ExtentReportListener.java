package api.utilities;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import api.utilities.extentReportManager.ExtentReportManager;


	

	public class ExtentReportListener implements ITestListener {

	    ExtentReports extent =
	            ExtentReportManager.getReportObject();

	    ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	    @Override
	    public void onTestStart(ITestResult result) {

	        ExtentTest extentTest =
	                extent.createTest(result.getMethod().getMethodName());

	        test.set(extentTest);

	        test.get().info("Test execution started");
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {

	        test.get().pass("Test Passed");

	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        test.get().fail("Test Failed");

	        if (result.getThrowable() != null) {
	            test.get().fail(result.getThrowable());
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {

	        test.get().skip("Test Skipped");

	        if (result.getThrowable() != null) {
	            test.get().skip(result.getThrowable());
	        }
	    }

	    @Override
	    public void onStart(ITestContext context) {

	        System.out.println("===== Test Execution Started =====");

	    }

	    @Override
	    public void onFinish(ITestContext context) {

	        extent.flush();

	        System.out.println("===== Test Execution Finished =====");

	    }
	}
	
	

