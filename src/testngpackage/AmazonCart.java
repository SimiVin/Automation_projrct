package testngpackage;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonCart {
	
	ChromeDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
	}
	
	@Test
	public void sarech()
	{
		String parentWindow=driver.getWindowHandle();
		System.out.println("Parent window title"+driver.getTitle());
		driver.findElement(By.xpath("/html/body/div/div[1]/div[3]/div/div/form/div/div/span/span/button")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phone");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		
		Set <String> allwindow=driver.getWindowHandles();
		for(String handle:allwindow)
		{
			if(!handle.equalsIgnoreCase(parentWindow))
			{
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("//*[@id=\"a-autoid-1-announce\"]")).click();

				driver.close();
			}
			driver.switchTo().window(parentWindow);
		}
	}
}

//driver.findElement(By.xpath("//*[@id=\"a-autoid-1-announce\"]")).click();
