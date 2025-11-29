package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedCheckavliButton {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}

	@Test
	public void checkbutton()
	{
		WebElement li=driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		String ai=li.getAttribute("value");
		System.out.println("value"+ai);
		
	}
}
