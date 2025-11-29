package testngpackage;


import org.testng.annotations.BeforeTest;

import org.testng.annotations.Test;

//import java.sql.DriverAction;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EbayMouse {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https:/ebay.com/");
	}
	
	@Test
	public void mouseovercheck()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement signin=driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/a"));
		Actions act=new Actions(driver);
		act.moveToElement(signin).perform();
		//WebElement acco=driver.findElement(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"));
		//acco.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='vl-flyout-nav']/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
	}
}
