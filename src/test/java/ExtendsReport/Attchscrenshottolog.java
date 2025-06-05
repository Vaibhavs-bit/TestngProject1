package ExtendsReport;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Attchscrenshottolog {
	public static WebDriver driver;
@Test
public void Extendrepot() throws IOException
{ 
	ExtentReports myreport=new ExtentReports();
	File file=new File("myreports.html");
	ExtentSparkReporter spark=new ExtentSparkReporter(file);
	myreport.attachReporter(spark);
	
	
	
	WebDriverManager.edgedriver().setup();
    driver=new EdgeDriver();
    driver.manage().window().maximize();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    String base64codeshot=capturebase64screenshot();
	String path=capturefilescreenshot("OrangeHRM.png");
	//passed testscript:
	myreport.createTest("Test1", "Base64 Screenshot Test")
    .info("Base64 Screenshot taken")
    .addScreenCaptureFromBase64String(base64codeshot);

    myreport.createTest("Test2", "File-based Screenshot Test")
    .info("File Screenshot taken")
    .addScreenCaptureFromPath(path);
	
	Throwable t= new Throwable();
	//failed testcases:
	myreport.createTest("Test3").info("this is  info").fail(t,MediaEntityBuilder.createScreenCaptureFromBase64String(base64codeshot).build());
	myreport.createTest("Test4").info("this is  info").fail(t,MediaEntityBuilder.createScreenCaptureFromBase64String(base64codeshot).build());
	myreport.createTest("Test5").info("this is  info").fail(t,MediaEntityBuilder.createScreenCaptureFromPath(path).build());


	myreport.flush();
	driver.quit();
	Desktop.getDesktop().browse(new File("myreports.html").toURI());
	
}
//for Base64code screen shot we are creating saparate nathod:
public static String capturebase64screenshot()
{
	TakesScreenshot shot=((TakesScreenshot)driver);
	String base64codeshot=shot.getScreenshotAs(OutputType.BASE64);
	System.out.println("Base64-Screenshot has been taken succesfully");
	return base64codeshot;
	
}
//for file based screen shot we are creating saparate nathod:
public static String capturefilescreenshot(String Filename)
{
	TakesScreenshot pic=((TakesScreenshot)driver);
	File source=pic.getScreenshotAs(OutputType.FILE);
	File destination=new File("./Testng/testResult-TestEvedence/"+Filename);
	try {
		FileUtils.copyFile(source, destination);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	System.out.println("file-Screenshot has been taken succesfully");
		
	 return destination.getAbsolutePath();
}
}
