package Extentreportusingannotaions;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass 
{
	WebDriver ddriver;
	ExtentTest testupdate;
	ExtentReports TestArtifacts;
	ExtentSparkReporter reporttype;
	
 public static WebDriver driver;
 @BeforeTest
 public void setupforbrowser()
 {
	 WebDriverManager.edgedriver().setup();
	 driver=new EdgeDriver();
	 driver.manage().window().maximize();
 }
 @AfterMethod//here we can capture the screen shot.
 public void quitebrowser(Method method,ITestResult result)
 {
	 
	 testupdate=TestArtifacts.createTest("Testcase name  :"+method.getName());
	 String evidence=screenshotmethod(result.getName());
	 
	 if(result.getStatus()==ITestResult.FAILURE)
	 {
		 testupdate.fail("Test:Failed!!!!-Not working as expected"+ result.getThrowable(),
                 MediaEntityBuilder.createScreenCaptureFromPath(evidence).build()); 
	 }
	 else if(result.getStatus()==ITestResult.FAILURE)
	 {
		 testupdate.info("Testcase Paassed!!!!-Working as Expected");
	 }
	 else if(result.getStatus()==result.SKIP)
	 {
		 testupdate.info("Testcase Skipped-Need Clarification");
	 }
	 
 }
 @AfterTest
public void exitbroweser()
{
	 driver.quit();
}
 ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
 @BeforeSuite
 public void reportcode()
 {
      TestArtifacts=new ExtentReports();
      reporttype=new ExtentSparkReporter("TestResults.html");
      TestArtifacts.attachReporter(reporttype);
	 
	 
 }
 public String screenshotmethod(String Filename)
 {
	 TakesScreenshot ts= ((TakesScreenshot)driver);
	 File destination=ts.getScreenshotAs(OutputType.FILE);
	 File source=new File("./Testng/testResult-TestEvedence/"+Filename);
	 try {
		FileUtils.copyFile(destination, source);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace(); 
	}
	 return destination.getAbsolutePath();

	
}
 @AfterSuite
 public void loadreport() throws IOException
 {
	 TestArtifacts.flush();
	 Desktop.getDesktop().browse(new File("TestResults.html").toURI());
 }
}


