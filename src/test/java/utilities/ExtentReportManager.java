package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener
{
	public ExtentSparkReporter esr;
	public ExtentReports er;
	public ExtentTest test;
	
	public  void onStart(ITestContext context) {
		
				String timeAndDate= new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
				String name="Test Report-" + timeAndDate + ".html";
				esr=new ExtentSparkReporter(".\\Reports\\"+name);
				esr.config().setDocumentTitle("Automation Report");
				esr.config().setReportName("Functional Testing");
				esr.config().setTheme(Theme.DARK);
				
				er=new ExtentReports();
				er.attachReporter(esr);
				er.setSystemInfo("Application", "OpenCart");
				er.setSystemInfo("User Name",System.getProperty("user.name"));
				
				String os=context.getCurrentXmlTest().getParameter("os");
				er.setSystemInfo("Operating System",os );
				
				String br=context.getCurrentXmlTest().getParameter("browser");
				er.setSystemInfo("Browser",br);
				
		
		  }
	
	 public  void onTestSuccess(ITestResult result) {
		    
		 		test=er.createTest(result.getName());
		 		test.log(Status.PASS, "Test Case Passed: "+ result.getName());
		 
		  }
	 public void onTestFailure(ITestResult result) {
		 
		 	test=er.createTest(result.getName());
	 		test.log(Status.FAIL, "Test Case Failed: "+ result.getName());
		    
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		 
		 	test=er.createTest(result.getName());
	 		test.log(Status.SKIP, "Test Case Skipped: "+ result.getName());
		    
		  }
	
	 public void onFinish(ITestContext context) {
		    
		 	er.flush();
		 
		  }
}
