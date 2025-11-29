package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class LogoCheck {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void logo()
	{
		WebElement log=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		if(log.isDisplayed())
		{
			System.out.println("logo is present");
		}
		else
		{
			System.out.println("logo not present");
		}
	}
	
}
        