package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookLogin {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
	}
	
	@Test
	public void logincheck()
	{
		driver.findElement (By.id("email")).sendKeys("abcd@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("abcd@123");
		driver.findElement(By.name("login")).click();
	}

}
