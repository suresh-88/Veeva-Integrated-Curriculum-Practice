package TestNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListener implements ITestListener {
	
	public void onStart(ITestContext result) {
	    System.out.println("All tests started executing.........");
	  }
	public void onTestStart(ITestResult result) {
		System.out.println("This test got started...");
	  }
	public void onTestSuccess(ITestResult result) {
		System.out.println("This test is success");
	  }
	public void onTestFailure(ITestResult result) {
		System.out.println("This test is failed");
	  }
	public void onTestSkipped(ITestResult result) {
		System.out.println("This test is skipped");
	  }
	public void onFinish(ITestContext result) {
		System.out.println("All tests finished executing..........");
	  }
}
