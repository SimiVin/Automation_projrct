package testngpackage;

import java.awt.AWTException;


import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileuploadPg {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
	}
	
	@Test 
	public void wordpdf() throws InterruptedException, AWTException
	{
		driver.get("https://www.ilovepdf.com/word_to_pdf");	
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		Thread.sleep(2000);
		fileupload("C:\\software_testing\\Test Scenario for OTP field.docx");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"processTaskTextBtn\"]")).click();
		
	}

	private void fileupload(String filepath) throws AWTException {
		
		StringSelection ste=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ste, null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.delay(2000);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		robo.delay(2000);
		
		
	}
	
	
}
