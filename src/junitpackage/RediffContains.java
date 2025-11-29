package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffContains {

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
		WebElement userName=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		userName.sendKeys("simi");
		driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
	}
}
