package Alltheprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class QSpider 
{
@Test
public void m1() throws InterruptedException
{
	WebDriverManager.firefoxdriver().driverVersion("140.0.2").setup();
    FirefoxDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//li[@class='relative flex items-center justify-between  ps-5 pe-2 text-[15px] text-black rounded-e-sm py-1 mt-1 cursor-pointer'][1]")).click();
}
}