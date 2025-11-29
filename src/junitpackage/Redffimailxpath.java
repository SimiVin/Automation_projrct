package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redffimailxpath {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	
	@Test
	public void checkaval()
	{
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[3]/div/input")).sendKeys("simi");
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[4]/input")).click();
	}
	
}

