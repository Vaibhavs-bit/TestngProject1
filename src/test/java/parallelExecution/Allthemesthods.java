package parallelExecution;


import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

@Listeners({ITestListernrs.class})
public class Allthemesthods
{
@Test(priority=1)
public void abhi() throws InterruptedException
{
Abhibus abhi=new Abhibus();
 abhi.login();
}
@Test(priority=2)
public void flipkart() throws InterruptedException
{
flipkart flip=new flipkart();
 flip.login();
}
@Test(priority=3)
public void Zing() throws InterruptedException
{
Zingbus zing=new Zingbus();
zing.login();
}
@Test(priority=4)
public void failtest()
{
WebDriverManager.edgedriver().setup();
EdgeDriver driver=new EdgeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
driver.get("https://www.abhibus.com/");
driver.findElement(By.xpath("//a[@class='btn btn-search text-neutral-0 dark filled primary lg rounded-xl inactive button1']")).click();
driver.close();
}
@Test(dependsOnMethods = {"failtest"})
public void skipped()
{
WebDriverManager.edgedriver().setup();
EdgeDriver driver=new EdgeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
driver.get("https://www.abhibus.com/");
driver.findElement(By.xpath("//a[@class='btn btn-search text-neutral-0 dark filled primary lg rounded-xl inactive button']")).click();
driver.close();
}

}
