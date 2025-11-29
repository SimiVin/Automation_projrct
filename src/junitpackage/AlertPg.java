package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlertPg {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/simi%20vincent/Desktop/alert_box.html");
	}
	
	@Test
	public void alertcheck() throws Exception
	{
		WebElement display=driver.findElement(By.xpath("/html/body/input[1]"));
		display.click();
		Alert a=driver.switchTo().alert();
		String textalert=a.getText();
		a.accept();//dismiss()
		System.out.println(textalert);
		WebElement firstname=driver.findElement(By.xpath("/html/body/input[2]"));
		firstname.sendKeys("simi");
		WebElement lastname=driver.findElement(By.xpath("/html/body/input[3]"));
		lastname.sendKeys("vincent");
		
		WebElement drop=driver.findElement(By.xpath("/html/body/select"));
		Select m=new Select(drop);
		m.selectByVisibleText("college");
		
		List <WebElement> links=driver.findElements(By.tagName("a"));
		int count=links.size();
		System.out.println(count);
		
		for(WebElement el:links)
		{
			String urlinks=el.getAttribute("href");
			URI ob=new URI(urlinks);
			HttpURLConnection conn=(HttpURLConnection)ob.toURL().openConnection();
			int code=conn.getResponseCode();
			System.out.println(code);
		
		}
		
	}
	
}
