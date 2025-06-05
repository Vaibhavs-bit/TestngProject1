package Assert;

import static org.testng.Assert.assertEquals;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class hardassert 
{
@Test
public void normalasser()
{
	WebDriverManager.edgedriver().setup();
	EdgeDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	driver.get("http://hrm.sti.com/symfony/web/index.php/auth/login");
	String Actaual ="http://hrm.sti.com/symfony/web/index.php/auth/login";
	String expected=driver.getCurrentUrl();
	System.out.println(Actaual+"====="+expected);
	assertEquals(Actaual, expected);
	System.out.println("under smoke");
    driver.close();
}
}
