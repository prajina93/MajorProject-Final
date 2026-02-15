package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class base {
public WebDriver driver;
String url="https://demowebshop.tricentis.com/";

ExtentHtmlReporter report;
 protected ExtentTest Test;
 protected ExtentReports extent;

@BeforeTest
public void setup() {
	report=new ExtentHtmlReporter("./Report/myreport.html");
	report.config().setDocumentTitle("Automation Testing");
	report.config().setReportName("Functional Testing");
	report.config().setTheme(Theme.DARK);
	
	extent=new ExtentReports();
	extent.attachReporter(report);
	
	extent.setSystemInfo("Hostname", "Localhost");
	extent.setSystemInfo("OS", "windows");
	extent.setSystemInfo("Testname", "Prajina");
	extent.setSystemInfo("Browser", "chrome");
	
	driver=new ChromeDriver();
	driver.manage().window().maximize();
}
@BeforeTest
public void url() {
	driver.get(url);
}
@AfterMethod
public void browserclose(ITestResult result) {
	if(result.getStatus()==ITestResult.FAILURE )
	{
		Test.log(Status.FAIL, "Test case failed"+result.getName());
		Test.log(Status.FAIL, "Test case failed"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SKIP )
	{
		Test.log(Status.SKIP, "Test case skipped"+result.getName());
		Test.log(Status.SKIP, "Test case skipped"+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SUCCESS )
	{
		Test.log(Status.PASS, "Test case passed"+result.getName());
	}
}
@AfterTest
public void endReport() {
	extent.flush();
}
}
