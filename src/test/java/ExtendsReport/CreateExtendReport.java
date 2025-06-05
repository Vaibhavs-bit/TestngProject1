package ExtendsReport;

import org.testng.annotations.Test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class CreateExtendReport 
{
	@Test
public void Reportgenerate() throws IOException
{
	ExtentReports myreport=new ExtentReports();
	File file=new File("myreports.html");
	ExtentSparkReporter spark=new ExtentSparkReporter(file);
	myreport.attachReporter(spark);
	
	ExtentTest Test1=myreport.createTest("Test iD:1001");
	Test1.pass("thsi is passed testcase");
	ExtentTest Test2=myreport.createTest("Testcase id:1002");
	Test2.log(Status.FAIL, "This is Failed");
	myreport.createTest("Testcase iD:1002").skip("this is Skipped");
	myreport.flush();
	Desktop.getDesktop().browse(new File("myreports.html").toURI());
	
}	
}
