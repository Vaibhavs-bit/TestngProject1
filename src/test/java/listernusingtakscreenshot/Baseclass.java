package listernusingtakscreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass 
{
public static WebDriver driver;
public static String Subfolderscrenshot;
@BeforeTest
public void setup()
{
	WebDriverManager.edgedriver().setup();
	driver=new EdgeDriver();
	driver.manage().window().maximize();
}
@AfterTest
public void teardown() 
{
	
 driver.quit();
}
public void Screenshotmethod(String Filename)
{
	
	if(Subfolderscrenshot == null)
	{
		LocalDateTime myDateObj = LocalDateTime.now();
	    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("ddMMyyyyHHmmss");
	     Subfolderscrenshot = myDateObj.format(myFormatObj);
	 	}	
 TakesScreenshot ts= ((TakesScreenshot)driver);
 File destination=ts.getScreenshotAs(OutputType.FILE);
 File source=new File("./Testng/testResult-TestEvedence/"+Subfolderscrenshot+"/"+Filename);
 try {
	FileUtils.copyFile(destination, source);
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace(); 
}
 System.out.println("Screenshot saved succesfully"); 
 

}
}
