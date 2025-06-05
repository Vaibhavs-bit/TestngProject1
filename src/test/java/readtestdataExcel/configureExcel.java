package readtestdataExcel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class configureExcel
{	
@DataProvider(name="testdata",parallel = true)
@Test
public String[][] excel() throws IOException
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
		 
	      data[i][j]=df.formatCellValue(sheet.getRow(i+1).getCell(j));//to Convert AQny type of data into the String type of data
	      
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

