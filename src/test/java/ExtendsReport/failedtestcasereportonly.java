package ExtendsReport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class failedtestcasereportonly
{
@Test
public void Extendsreportss() throws IOException
{  
	// Create Objecy of the ExtentReports class 
	ExtentReports myreport=new ExtentReports();
	
	//To genarate spark report create the object for the ExtentSparkReporter class and provide the file name in it.
	ExtentSparkReporter passtestcase=new ExtentSparkReporter("Passtestresult.html");
	ExtentSparkReporter FailTestcase=new ExtentSparkReporter("failtestresult.html");
	
	//Apply filter to both referenec variables(passtestcase/FailTestcase)
	passtestcase.filter().statusFilter().as(new Status[] {Status.PASS}).apply();
	FailTestcase.filter().statusFilter().as(new Status[] {Status.FAIL}).apply();
	
	//Attach the report to Extent report by passing reference variable of ExtentSparkReporter class. 
	myreport.attachReporter(passtestcase,FailTestcase);
	
	//write the code or create the test cases.
    myreport.createTest("Testcaseid:1001").info("Tescaseid 1001-details").pass("this is pass");
    myreport.createTest("Testcaseid:1002").info("Tescaseid 1001-details").fail("this is pass");
    
    //flush the Extent report 
    myreport.flush();
    
   //And this is used toopen report from path automatically for pass and failed testcases.
	Desktop.getDesktop().browse(new File("Passtestresult.html").toURI());
	Desktop.getDesktop().browse(new File("failtestresult.html").toURI());
	
}

}
