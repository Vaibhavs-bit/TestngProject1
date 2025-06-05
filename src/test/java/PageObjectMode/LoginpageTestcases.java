package PageObjectMode;
import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
public class LoginpageTestcases extends Baseclass
{
	WebDriver driver;

	@Test
	public void Testcaseid1001()
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		LoginpageReporcitory login=new LoginpageReporcitory(driver);
		login.ContrieField("India");
		login.Radiobutton1();
	}
	@Test
	public void Testcaseid1002()
	{
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		LoginpageReporcitory login=new LoginpageReporcitory(driver);
		login.Dropdown();
		String Acceptedreult=driver.getCurrentUrl();
		String Actualresult="https://www.qaclickacademy.com/)";
	    assertEquals(Actualresult, Actualresult);
				
	}
	

}
