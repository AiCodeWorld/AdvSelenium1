package listnerUtility;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;


public class Listnerimplementation implements ITestListener, ISuiteListener
{

	@Override
	public void onStart(ISuite suite) {
		Reporter.log("report config",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		Reporter.log("execution backup",true);	
	}

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("execution started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("execution successfully done",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log("execution failed",true);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Reporter.log("execution skipped",true);
		
		Date date = new Date();
		  String newdate = date.toString().replace(" ", "_").replace(":", "_");
		  
//		  TakesScreenshot ts = (TakesScreenshot)driver;
//		  File temp = ts.getScreenshotAs(OutputType.FILE);;
//		  File perm = new File("./screenshot/"+testname+"_"+newdate+".png");
//		  FileHandler.copy(temp, perm);
	}

}
