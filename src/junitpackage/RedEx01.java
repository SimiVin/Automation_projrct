package junitpackage;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class RedEx01 {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void checklinks()
	{
		List <WebElement> links=driver.findElements(By.tagName("a"));
		int coulink=links.size();
		if(coulink==30)
		{
			System.out.println("link count is 30");
			
		}
		else
		{
			System.out.println(coulink+" link count is less than 30");
		}
		
		WebElement texts=driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[1]/h2"));
		String avl = texts.getText();
		System.out.println(avl+ "text is present");
		
	}

}
