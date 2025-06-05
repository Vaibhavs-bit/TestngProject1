package Invocations;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Invocationpool 
{
@Test(invocationCount=4, invocationTimeOut=20000)
public void invocations1() throws InterruptedException
{
	WebDriverManager.edgedriver().setup();
	EdgeDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.get("https://www.abhibus.com/");
	Thread.sleep(3000);
	driver.close();
	
}
}
