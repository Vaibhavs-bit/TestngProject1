package PageObjectMode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginpageReporcitory 
{
	WebDriver driver;
// Creaote an A Contructor//initilization
	 LoginpageReporcitory(WebDriver driver)
	{
		this.driver=driver;
	}
	 

By ContrieField=By.xpath("//input[@id='autocomplete']");
By FirstCheckBOx=By.xpath("//input[@id='checkBoxOption1']");
By Opentab=By.xpath("//a[@id='opentab']");
By Dropdown=By.xpath("//select[@id='dropdown-class-example']");
By Radiobutton1=By.xpath("//label[normalize-space()='Radio1']");
By Radiobutton2=By.xpath("//label[normalize-space()='Radio2']");
By Radiobutton3=By.xpath("//label[normalize-space()='Radio3']");
By OpenWindow=By.xpath("//button[@id='openwindow']");
By enternamefield=By.xpath("//input[@id='name']");
By hiddentext=By.xpath("//input[@id='hide-textbox']");
By showfield=By.xpath("//input[@id='show-textbox']");
By Mousehower=By.xpath("//button[@id='mousehover']");
By Alertbutton=By.xpath("//input[@id='alertbtn']");
By Confirmbutton=By.xpath("//input[@id='confirmbtn']");
//declaration of the method for each elemment
public void ContrieField(String Contrie)
{
	driver.findElement(Confirmbutton).sendKeys(Contrie);
}
public void FirstCheckBOx()
{
 driver.findElement(FirstCheckBOx).click();
}
public void Opentab()
{
driver.findElement(Opentab).click();
}
public void Dropdown()
{
driver.findElement(Dropdown).click();
}
public void Radiobutton1()
{
	driver.findElement(Radiobutton1).click();
}
public void Radiobutton2()
{
	driver.findElement(Radiobutton2).click();
}
public void Radiobutton3()
{
	driver.findElement(Radiobutton3).click();
}


}
