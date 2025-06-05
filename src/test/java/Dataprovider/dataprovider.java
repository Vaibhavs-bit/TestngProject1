package Dataprovider;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dataprovider
{
@Test(dataProvider = "testdata")
public void login(String username,String password)
{
	WebDriverManager.edgedriver().setup();
	WebDriver driver=new EdgeDriver();
	driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.xpath("(//input[@name='username'])[1]")).sendKeys(username);
	driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys(password);
	driver.close();	
	
	
}
@DataProvider
public Object[][] testdata()
{
	Object[][] data=new Object[2][2];
	data[0][0]="Admin";
	data[0][1]="admin123";
	data[1][0]="Admin";
	data[1][1]="123";
	
	return data;
	
}

}
