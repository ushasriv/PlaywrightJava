package util;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;
	
	public static ExtentReports getInstance()
	{
		if(extent == null)
		{
			String timestamp = new SimpleDateFormat("dd.MM.yyyy_HH.mm.ss").format(new Date());
			String repName = "ExtentReport-" + timestamp + ".html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(".\\test-output\\" + repName);
			extent = new ExtentReports();
			extent.attachReporter(reporter);
		}
		return extent;
	}
}
