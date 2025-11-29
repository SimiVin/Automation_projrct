package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void radiobtCheck()
	{
		Boolean radio=driver.findElement(By.xpath("//input[@value='m']")).isDisplayed();
		
		if(radio)
		{
			System.out.println("selected");
		}
		else
		{
			System.out.println("not selected");
		}
	}
}
