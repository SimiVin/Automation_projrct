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

public class RedDatadriven {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver =new ChromeDriver();
		
		
	}

	@Test
	public void raddriven() throws IOException
	{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		FileInputStream str=new FileInputStream("C:\\Users\\simi vincent\\Desktop\\datadriven.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(str);
		XSSFSheet sheet=book.getSheet("Sheet2");
		int rowcount=sheet.getFirstRowNum();
		
		DataFormatter forma=new DataFormatter();
		
		for(int i=1;i<=rowcount;i++)
		{
			XSSFRow row=sheet.getRow(i);
			String name=forma.formatCellValue(row.getCell(0));
			String choose=forma.formatCellValue(row.getCell(1));
			driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).sendKeys(name);
			driver.findElement(By.xpath("//*[contains(@name,'login')]")).sendKeys(choose);
		}
	}

}
