package junitpackage;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class LinkTagname {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	
	@Test
	public void linkcount()
	{
		List <WebElement> li=driver.findElements(By.tagName("a"));
		int licount=li.size();
		System.out.println("Total links in facebook page "+licount);
	
		for(WebElement el : li)
		{
			String hcount=el.getAttribute("href");
			String text=el.getText();
			System.out.println(text +"................" +hcount);
		
		}
	}
}
