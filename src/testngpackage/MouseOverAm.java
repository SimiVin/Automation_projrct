package testngpackage;

import org.testng.annotations.BeforeTest;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseOverAm {

ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://amazon.in");
	}

	@Test
	public void mouseover()
	{
		WebElement signin=driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		Actions act=new Actions(driver);
		act.moveToElement(signin).perform();
		WebElement acco=driver.findElement(By.xpath("//div[@id='nav-al-your-account']/ul/li/a/span"));
		acco.click();
		
	}
}
