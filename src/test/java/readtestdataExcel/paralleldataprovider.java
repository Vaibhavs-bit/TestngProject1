package readtestdataExcel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class paralleldataprovider 
{
	@Test(dataProvider ="parallaly")
	public void parallel(String uswerrname,String password)
	{
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("(//input[@name='username'])[1]")).sendKeys(uswerrname);
		driver.findElement(By.xpath("(//input[@name='password'])[1]")).sendKeys(password);
		driver.close();		
		System.out.println(""+uswerrname);
		System.out.println(""+password);
	}
	@DataProvider(parallel = true)
	public String[][] parallaly() throws IOException
	{
		File excelfile= new File("./src/testdata.xlsx");
			System.out.println(""+excelfile.exists());
			FileInputStream fis=new FileInputStream(excelfile);
		    XSSFWorkbook workbook =new XSSFWorkbook(fis);
		    XSSFSheet sheet=workbook.getSheet("sheet1");
		    int countofrow=sheet.getPhysicalNumberOfRows();
		    int Countofcolumns=sheet.getRow(0).getLastCellNum();
		    
		    
		    String[][] data=new String[countofrow-1][Countofcolumns];
		    
		   for (int i = 0; i < countofrow-1; i++) 
		   {
			
			   for (int j = 0; j < Countofcolumns; j++)
			   {
				   DataFormatter df=new DataFormatter();
				 
			      data[i][j]=df.formatCellValue(sheet.getRow(i+1).getCell(j)); //to Convert AQny type of data into the String type of data
			      
			}
			   
				
			}
		   workbook.close();
		   fis.close();
		 for (String[] dataarra : data)
		 {
			 System.out.println(""+Arrays.toString(dataarra));
			   
		}
		   return data;
	}

}
