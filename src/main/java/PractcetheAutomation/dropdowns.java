package PractcetheAutomation;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileSystemUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropdowns 
{
  @Test
  public void drop() throws IOException
  {
	  WebDriverManager.edgedriver().setup();
	  EdgeDriver driver=new EdgeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	  WebElement drop=driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
	  drop.click();
	  Select S=new Select(drop);
	  S.selectByIndex(3);
	  
	  TakesScreenshot t=  ((TakesScreenshot)driver);
	  File source=t.getScreenshotAs(OutputType.FILE);
	  File destination=new File("C:\\Users\\vaibhavs\\eclipse-workspace\\smoketesting\\test-output\\dropdown.png");
	  FileUtils.copyFile(source, destination);
	 
	}
	}
  

