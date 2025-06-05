package Parameter;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testlavelparameter 
{
	WebDriver driver;
	 
	@Parameters({"url","username","password","edgebrowser","fireboxbrowser"})
	@Test
	public void lauchurl(String url ,String username ,String password ,String edgebrowser ,String fireboxbrowser)
	{
		
		if(edgebrowser.equals("Edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		else
		{
			
			 WebDriverManager.firefoxdriver().setup();
			 driver=new FirefoxDriver();
		}
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.get(url);
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		System.out.println(""+driver.getTitle());
		driver.close();
	}
	
	@Parameters({"url","username","password","edgebrowser","fireboxbrowser"})
	@Test
	public void Entercredecilas(String url ,String username ,String password ,String edgebrowser ,String fireboxbrowser)
	{
		if(fireboxbrowser.equals("Firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		else
		{
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.get(url);
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		System.out.println(""+driver.getTitle());
		driver.close();
	}
}
