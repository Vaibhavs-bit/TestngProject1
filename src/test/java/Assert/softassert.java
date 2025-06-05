package Assert;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class softassert 
{
@Test
public void soft()
{
	WebDriverManager.edgedriver().setup();
	EdgeDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	driver.get("https://www.flipkart.com/");
    String URL=driver.getCurrentUrl();
    String currurl="https://www.flipkart.com/";
    
    SoftAssert softassert=new SoftAssert();
    
    softassert.assertEquals(currurl, URL);
//=========================================================================================   
    
   System.out.println("Okatested");
   
   String Actualtitle=driver.getTitle();
   String ExpectedTitlw="flipkart.com"; 
   softassert.assertEquals(Actualtitle, ExpectedTitlw);
   System.out.println("under sanity--2");
   driver.close();
   
   softassert.assertAll();
   
}
}
