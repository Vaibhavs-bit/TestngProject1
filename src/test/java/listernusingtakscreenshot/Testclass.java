package listernusingtakscreenshot;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testclass extends Baseclass
{
	@Test(priority=1,testName = "abhibus")
	public void abhibus() 
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.abhibus.com/");
		
	}
	@Test(priority=2,testName = "rahulshettyacademy")
	public void rahulshettyacademy()
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String expected=driver.getCurrentUrl();
		String Actaul="https://rahulshettyacademy.com/AutomationPractice/ssdvser";
		Assert.assertEquals(expected, Actaul);
	
	}
	@Test(priority=4,testName ="Orangehrm" )
	public void Orangehrm() throws InterruptedException
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
	 	driver.findElement(By.name("password")).sendKeys("admin123"); 
	 	driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	 	String Expectedreult=driver.getCurrentUrl();
	 	String actaulresult="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index2";
	 	Assert.assertEquals(actaulresult, Expectedreult);
	 	
	}
	@Test(priority=3,testName = "zingbus")
	public void zingbus() 
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.zingbus.com/");
		
	}

}
