package Priority;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class priority 
{
@Test(priority =1)
public void prioritys() throws InterruptedException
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
    WebDriverWait w=new WebDriverWait(driver, 10);
	WebElement searchBox = driver.findElement(By.name("q"));
    searchBox.sendKeys("OpenAI");
    WebElement searchButton = w.until(ExpectedConditions.elementToBeClickable(By.name("btnI")));
    searchButton.click();
    Thread.sleep(5000);
	driver.close();
}
}
