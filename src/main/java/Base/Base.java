package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Base {
public 	WebDriver driver; 	//declare driver as public

String url="https://demowebshop.tricentis.com/"; 	
ExtentHtmlReporter report;
protected ExtentTest test;
protected ExtentReports extent;

@BeforeTest
public void setup() {
	driver=new ChromeDriver();		//initialize url of the web site
	driver.get(url);		//get url
	driver.manage().window().maximize();			//maximize the website window
	report=new ExtentHtmlReporter("./REPORT/myreport.html");		//initialize html reporter
	report.config().setDocumentTitle("Automation Mainproject");		//Create Document title name
	report.config().setReportName("Functional Testing");			//create Reportname
	report.config().setTheme(Theme.DARK);		//set the theme of the report
	extent=new ExtentReports();		//Main engine to initialize and attach the reporter
	extent.attachReporter(report);
	
	//create test entry
	extent.setSystemInfo("Host", "LocalHost"); //add environment/system details to  test report.
	extent.setSystemInfo("OS", "Windows");
	extent.setSystemInfo("Tester Name", "Aiswarya");
	extent.setSystemInfo("Browser", "Chrome");
}

//@Before method: Runs before each test method

@BeforeMethod
public void url() {
	driver.get(url); //browser to navigate to the given URL
	
}

@AfterMethod
public void browserclose(ITestResult result) {
	if(result.getStatus()==ITestResult.FAILURE) {
		test.log(Status.FAIL,"Test case failed "+result.getName());		//Logs specific steps
		test.log(Status.FAIL,"Test case Failed "+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SKIP) {
		test.log(Status.SKIP,"Test case skipped "+result.getName());
		test.log(Status.SKIP,"Test case skipped "+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SUCCESS) {
		test.log(Status.PASS,"Test case passed "+result.getName());
	}	
}


//@AfterTest: Runs after all test methods in a <test> tag
@AfterTest
public void end() { 
extent.flush();		//generate report
driver.quit();		//close the driver
}

}
