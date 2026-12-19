package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportsPractice implements ITestListener {
	ExtentSparkReporter extentreporter;
	ExtentReports extent;
	ExtentTest test;
	public void onStart(ITestContext result) {
	    extentreporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/MyReport.html");
	    extentreporter.config().setDocumentTitle("My Report");
	    extentreporter.config().setReportName("Tests report");
	    extentreporter.config().setTheme(Theme.DARK);
	    
	    extent = new ExtentReports();
	    extent.attachReporter(extentreporter);
	    
	    extent.setSystemInfo("computer", "thinkpad");
	    extent.setSystemInfo("os", "windows11");
	    extent.setSystemInfo("tester", "suresh");
	    extent.setSystemInfo("role", "tester");
	  }
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.PASS, result.getName());
	  }
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, result.getName());
		test.log(Status.FAIL, result.getThrowable());
	  }
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, result.getName());
	  }
	public void onFinish(ITestContext result) {
		extent.flush();
	  }
}
