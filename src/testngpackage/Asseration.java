package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Asseration {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https:/ebay.com/");
		
	}
	
	@Test
	public void titlecheckebay()
	{
		String title=driver.getTitle();
		String expected="Electronics, Cars, Fashion, Collectibles & More | eBay";
		Assert.assertEquals(expected,title);
	}
	
	@Test
	public void logo()
	{
		boolean logo=driver.findElement(By.xpath("//a[@class='gh-logo']")).isDisplayed();
		Assert.assertTrue(logo);
	}

}
