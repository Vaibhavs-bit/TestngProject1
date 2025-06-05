package Annotations;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class beforeaftertest
{
	@BeforeTest
	public void beforetest()
	{
		System.out.println("**Welcome to test**");
	}
	@AfterTest
	public void aftertest()
	{
	System.out.println("**thank you**");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("*******Start of the execution***");
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("********End of the execution******");
	}
	@BeforeMethod
	public void beforeallmethod()
	{
		System.out.println("Appliaction lauched successfully");
		
	}
	@AfterMethod
	public void afterallmethod()
	{
		;
		System.out.println("Appliaction closed successfully");
		
	}
@Test
public void lauchurl()
{
	WebDriverManager.edgedriver().setup();
	EdgeDriver driver=new EdgeDriver();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	System.out.println(""+driver.getTitle());
	System.out.println("regression2");
	driver.close();
}

@Test
public void Entercredecilas()
{
	WebDriverManager.edgedriver().setup();
	EdgeDriver driver=new EdgeDriver();
	driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	System.out.println(""+driver.getTitle());
	System.out.println("functional");
	
	driver.close();
}
}
