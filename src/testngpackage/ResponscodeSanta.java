package testngpackage;

import java.io.IOException;
import java.net.HttpURLConnection;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ResponscodeSanta {

	ChromeDriver driver;
	int brokenlink=0;
	int success=0;
	int invalid=0;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
	}
	
	@Test
	public void checkcode() throws Exception
	{
		List <WebElement> links=driver.findElements(By.tagName("a"));
		int lincount=links.size();
		System.out.println("total links "+lincount);
		
		for(WebElement el:links)
		{
			
			String hlink=el.getAttribute("href");
			success(hlink);
			
		}
		System.out.println("total success link "+success);
		System.out.println("total broken link "+brokenlink);
		System.out.println("total invalid link "+invalid);
		}

	private void success(String hlink) throws IOException, URISyntaxException {
		
		URI ob=new URI(hlink);
		HttpURLConnection conn=(HttpURLConnection)ob.toURL().openConnection();
		int code=conn.getResponseCode();
		if(code==200)
		{
			success++;
			System.out.println(hlink+"sueess link"+code);
		}
		else if(code==400)
		{
			brokenlink++;
			System.out.println(hlink+"broken link"+code);
		}
		else
		{
			invalid++;
			System.out.println("invaild");
		}
	}
	}

