package Dataprovider;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class partiallydataprovider 
{
	@Test(dataProvider = "testdata")
	public void login(String username)
	{
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("(//input[@name='username'])[1]")).sendKeys(username);
		driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys(username);
		//driver.close();	
		
	}
	@DataProvider(indices={0,3})
	public String[] testdata()
	{
		String[] data=new String[]
		{
		"Admin",
		"admin123",
		"Admin",
		"123"
	};
		return data;
	}
	}


