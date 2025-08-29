package Assert;

import static org.testng.Assert.assertEquals;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class hardassert 
{
@Test
public void normalasser()
{
	WebDriverManager.firefoxdriver().driverVersion("140.0.2").setup();
    FirefoxDriver driver=new FirefoxDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	String Actaual ="https://opensource-demo.orangehrmlive.com/web/index.php/auth/loerreexxgin";
	String expected=driver.getCurrentUrl();
	System.out.println(Actaual+"====="+expected);
	assertEquals(Actaual, expected);
	System.out.println("under smoke");
    driver.close();
    
}
}
