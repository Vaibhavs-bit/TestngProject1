package Ignore;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ignoretestlevel 
{
	
	@Test(groups = {"regression"})
	public void Ignore() throws InterruptedException
	{
		WebDriverManager.edgedriver().setup();
		EdgeDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.google.co.in/");
		WebElement frame=driver.findElement(By.xpath("//iframe[1]"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//button[@class='M6CB1c rr4y5c']")).click();
		driver.switchTo().defaultContent();	
		System.out.println("ignore");
		driver.close();
		}
	    
		public void m1() throws InterruptedException
		{
			WebDriverManager.edgedriver().setup();
			EdgeDriver driver=new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.get("https://www.google.co.in/");
			WebElement frame=driver.findElement(By.xpath("//iframe[1]"));
			driver.switchTo().frame(frame);
			driver.findElement(By.xpath("//button[@class='M6CB1c rr4y5c']")).click();
			driver.switchTo().defaultContent();	
			
			System.out.println("in m1");
			driver.close();
	}
	    public void m2() throws InterruptedException
		{
			WebDriverManager.edgedriver().setup();
			EdgeDriver driver=new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.get("https://www.google.co.in/");
			WebElement frame=driver.findElement(By.xpath("//iframe[1]"));
			driver.switchTo().frame(frame);
			driver.findElement(By.xpath("//button[@class='M6CB1c rr4y5c']")).click();
			driver.switchTo().defaultContent();	
			
			System.out.println("in m2");
			driver.close();
	}
	@org.testng.annotations.Ignore
	@Test
	public void Ignore2() throws InterruptedException
	{
		WebDriverManager.edgedriver().setup();
		EdgeDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.google.co.in/");
		WebElement frame=driver.findElement(By.xpath("//iframe[1]"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//button[@class='M6CB1c rr4y5c']")).click();
		driver.switchTo().defaultContent();	
		
		System.out.println("ignore2");
		driver.close();
}
}
