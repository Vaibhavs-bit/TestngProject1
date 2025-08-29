//package Alltheprograms;
//
//import java.awt.Robot;
//import java.awt.event.KeyEvent;
//import java.io.OutputStream;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.Alert;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.testng.annotations.Test;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class alltheprograms 
//{
//@Test
//public void test()
//{
//	WebDriverManager.firefoxdriver().driverVersion("140.0.2").setup();
//    FirefoxDriver driver=new FirefoxDriver();
//	driver.manage().window().maximize();
//	driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//	Alert a=driver.switchTo().alert();
//	a.sendKeys(null)
//	a.getText();
////=============================================
//Javascriptexecutor Je=(javascriptexecutor)driver)
//je.executescript("argument[0].setattribute('vaule','vaibhav')",webelement address);
//je.executescript("argument[0].getattribute('vaule','shendure')",webelement address);
//je.executescript("argument[0].scrollintoview(false)",webelement address);
//je.executescript("argument[0].scrollintoview(true)",webelement address);
//=============================================================================
//takescrenshot ts= (takscreenshot)driver);
//File source=ts.getscrenshotas(OutputType.FILE);
//File dest=new file("");
//FileUtils.copyFile(null, null);
//==============================
//driver.switchTo().frame(webelement adress);
//
//String parentwindow=driver.getWindowHandle();
// set<srting> childwindows=driver.getwindowhandl();
// for(cd:childwindows)
//	 if(parentwindow.equals(childwindows))
//	 {
//		 driver.switchTo().window(parentwindow);
//	 }
//  =======================================
//}
//}
