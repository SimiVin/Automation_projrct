package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookRescode {
	
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https:/www.facebook.com/");
		
	}
	@Test
	public void responscode() throws  Exception
	{
		List <WebElement> link=driver.findElements(By.tagName("a"));
		for(WebElement el : link)
		{
			String hcount=el.getAttribute("href");
			verifylink(hcount);
			
		}
		
	}
	private void verifylink(String hcount) throws Exception {
		URI ob=new URI(hcount);
		HttpURLConnection conn=(HttpURLConnection)ob.toURL().openConnection();
		int code=conn.getResponseCode();
		if(code==200)
		{
			System.out.println(hcount+"sueess link"+code);
		}
		else if(code==400)
		{
			System.out.println(hcount+"broken link"+code);
		}
		else
		{
			System.out.println("invaild");
		}
	}

}
