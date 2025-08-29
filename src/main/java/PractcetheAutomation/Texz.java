package PractcetheAutomation;

import java.util.concurrent.TimeUnit;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
 
public class Texz {
	
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		WebDriverManager.firefoxdriver().driverVersion("140.0.2").setup();
		driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(60,TimeUnit.SECONDS);
	}
	
    @Test
	void testLogin() throws InterruptedException
	{
		   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		   driver.manage().window().maximize();
		   driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	       driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");	
	       driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']")).click();
	       Thread.sleep(2000);
	       boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	       System.out.println("Logo displayed:"+status);
	       if(status==true)
	       {
	    	   driver.findElement(By.xpath("//a[text()='Logout']")).click();
	    	   Assert.assertTrue(true);
	       }
	       else
	       {
	    	   Assert.fail();	       
	       }
	}
	       
	       @AfterClass
	       void teardown()
	       {
	    	   driver.close();
	       }
	       
	
	
	
	
	
}      
	
	
	
	
	