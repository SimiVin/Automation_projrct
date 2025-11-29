package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPro {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Test
	public void logincheck()
	{
		driver.findElement(By.name("ulogin")).sendKeys("simi");
		driver.findElement(By.name("upass")).sendKeys("simi@123");
		driver.findElement(By.id("sub_login")).click();
	}

}
