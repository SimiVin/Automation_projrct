package testngpackage;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DtadrivenPg {
	
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		
	}
	
	@Test
	public void datadriven() throws IOException, InterruptedException
	{
		driver.get("https://facebook.com/");
		FileInputStream fil=new FileInputStream("C:\\Users\\simi vincent\\Desktop\\datadriven.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fil);
		XSSFSheet sheet=wb.getSheet("sheet1");
		int rowcount=sheet.getLastRowNum();	
		
		DataFormatter formatter=new DataFormatter();
		
		for(int i=1;i<=rowcount;i++)
		{
			XSSFRow row=sheet.getRow(i);
			String username=formatter.formatCellValue(row.getCell(0));
			String password=formatter.formatCellValue(row.getCell(1));
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(username);
			driver.findElement(By.name("pass")).sendKeys(password);
			driver.findElement(By.name("login")).click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
	}
	

}
