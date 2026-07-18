package com.listeners;
import java.text.SimpleDateFormat;
	import java.util.Date;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	public class extentManager {



	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {

	        if (extent == null) {

	            String timeStamp =
	                    new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());

	            String reportPath =
	                    System.getProperty("user.dir")
	                    + "/Reports/Automation_Report_" + timeStamp + ".html";

	            ExtentSparkReporter spark =
	                    new ExtentSparkReporter(reportPath);

	            spark.config().setDocumentTitle("ECommerce Automation Report");
	            spark.config().setReportName(" Automation Execution Report");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);

	            extent.setSystemInfo("Tester", "Harshini");
	            extent.setSystemInfo("Framework", "Maven + TestNG");
	            extent.setSystemInfo("Java Version",
	                    System.getProperty("java.version"));
	            extent.setSystemInfo("OS",
	                    System.getProperty("os.name"));

	        }

	        return extent;
	    }

	}


