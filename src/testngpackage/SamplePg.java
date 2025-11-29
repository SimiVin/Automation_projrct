package testngpackage;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SamplePg {
	
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/simi%20vincent/Desktop/alert_box.html");
		
	}
	
	@Test (enabled=false)
	public void screen() throws IOException
	{
		File sc=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sc, new File("C:\\Users\\simi vincent\\Pictures\\Screenshots\\aba.png"));
	}
	
	@Test (enabled=false)
	public void webscreen() throws IOException
	{
		WebElement links=driver.findElement(By.name("link"));
		File wesc=links.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(wesc, new File("./short/link.png"));
	}
	
	@Test  (enabled=false)
	public void upload() throws FileNotFoundException, AWTException, InterruptedException
	{
		driver.findElement(By.id("up")).click();
		Thread.sleep(2000);
		fileup("C:\\eula.1033.txt");
		System.out.println("file uploaded");
		
	}

	private void fileup(String filepath) throws FileNotFoundException, AWTException {
		
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str,null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		
		
	}
	
	@Test (enabled=false)
	public void datadriven() throws IOException
	{
		
		FileInputStream stream=new FileInputStream("C:\\Users\\simi vincent\\Desktop\\datadriven.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(stream);
		XSSFSheet sheet=book.getSheet("sheet2");
		int rcount=sheet.getLastRowNum();
		DataFormatter forma=new DataFormatter();
		
		for(int i=1;i<=rcount;i++)
		{
			XSSFRow row=sheet.getRow(i);
			String first=forma.formatCellValue(row.getCell(0));
			String last=forma.formatCellValue(row.getCell(1));
			driver.findElement(By.name("firstname")).sendKeys(first);
			driver.findElement(By.name("lastname")).sendKeys(last);
		}
		
		
	}
	@Test
	public void scroll()
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollheight)");
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	
	}
	
	
	

}
