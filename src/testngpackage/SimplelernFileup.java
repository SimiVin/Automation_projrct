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

public class SimplelernFileup {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		
		
	}
	
	@Test
	public void fileup() throws InterruptedException, AWTException
	{
		driver.get("https://demo.guru99.com/test/upload/");	
		driver.findElement(By.id("uploadfile_0")).click();
		//driver.findElement(By.id("uploadfile_0")).sendKeys("C:\\software_testing\\Test Scenario for WHATSAPP,CART.pdf");
		Thread.sleep(2000);
		fileUpload("C:\\software_testing\\Test Scenario for WHATSAPP,CART.pdf");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
	}

	private void fileUpload(String filepath) throws AWTException {
		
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


