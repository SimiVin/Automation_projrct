package testngpackage;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScrresnShort {
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/simi%20vincent/Desktop/alert_box.html");
	}

	@Test
	public void  screenshort() throws IOException
	{
		File copys=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(copys,new File("C:\\Users\\simi vincent\\Pictures\\Screenshots\\aaa.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File buttonimg=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttonimg, new File("./screenshort/buttonshort.png"));
		
	}
}
