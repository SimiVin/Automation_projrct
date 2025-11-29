package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleCheck {
	
	ChromeDriver driver;
	
	@Before
	public void setUp()
	{
		driver =new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void titlechecking()
	{
		String exTitle="Google";
		String actTitle=driver.getTitle();
		if(exTitle.equals(actTitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

	@After
	public void ends()
	{
		driver.close();
	}
}
