package Adactin_Utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport implements ITestListener {
	
	public ExtentSparkReporter report;
//	It provides the basic info of the document like [Report name,document title,theme ]
	public ExtentReports extent;
//	It provides the basic info of the User like[username,hostname,OS,browser,Environment ]
	public ExtentTest test;
//	t provides the basic info of the TestCases	[Pass,fail,skip]
	
	
	
	public void onStart(ITestContext tr) {
		report = new ExtentSparkReporter("C:\\Users\\Personal\\eclipse-workspace1\\GroceNGoMart_01\\Reports\\AdactinReport.html");
		report.config().setReportName("Adactin-Login-search Functionality");
		report.config().setDocumentTitle("Adactin_Report");
		report.config().setTheme(Theme.DARK);
		
		
		extent = new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Username", "Anwesh");
		extent.setSystemInfo("Hostname", "LocalHost");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Browser", "Chrome,Edge,Firefox");	
		
	}
	
	public void onTestSuccess(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.PASS, MarkupHelper.createLabel(tr.getName(), ExtentColor.GREEN));
		
	}
	
	public void onTestFailed(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.FAIL, MarkupHelper.createLabel(tr.getName(), ExtentColor.RED));
		
	}
	public void onTestSkipped(ITestResult tr) {
		test = extent.createTest(tr.getName());
		test.log(Status.SKIP, MarkupHelper.createLabel(tr.getName(), ExtentColor.BLUE));
		
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();    // it will remove the unnessary data
	}
	
	
	
}

}
