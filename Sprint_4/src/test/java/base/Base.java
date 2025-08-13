package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utils.ExtentReportManager;


public class Base {
	
	ExtentReports extent;
    ExtentTest test;
	
	@BeforeSuite
    public void setupReport() {
        extent = ExtentReportManager.getInstance();
    }
	
	 @AfterSuite
	    public void tearDown() {
	        extent.flush();
	    }

}
