package api.utilities;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class extentReportManager {


	
	public static class ExtentReportManager {

	    private static ExtentReports extent;

	    public static ExtentReports getReportObject() {

	        if (extent == null) {

	            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
	                    .format(new Date());

	            String reportPath = System.getProperty("user.dir")
	                    + File.separator
	                    + "reports"
	                    + File.separator
	                    + "ExtentReport_"
	                    + timestamp
	                    + ".html";

	            ExtentSparkReporter reporter =
	                    new ExtentSparkReporter(reportPath);

	            reporter.config().setReportName("API Automation Test Report");
	            reporter.config().setDocumentTitle("API Test Execution Report");

	            extent = new ExtentReports();

	            extent.attachReporter(reporter);

	            extent.setSystemInfo("Project", "API Automation");
	            extent.setSystemInfo("Environment", "Test");
	            extent.setSystemInfo("Tester", "QA");
	            extent.setSystemInfo("OS", System.getProperty("os.name"));
	            extent.setSystemInfo("Java Version",
	                    System.getProperty("java.version"));
	        }

	        return extent;
	    }
	}
}
	

