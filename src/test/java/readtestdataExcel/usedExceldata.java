package readtestdataExcel;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class usedExceldata
{
@Test(dataProvider ="testdata",dataProviderClass = configureExcel.class)
public void testdataexcel(String uswerrname,String password)
{
	WebDriverManager.edgedriver().setup();
	WebDriver driver=new EdgeDriver();
	driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.xpath("(//input[@name='username'])[1]")).sendKeys(uswerrname);
	driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys(password);
	driver.close();		
}
}
