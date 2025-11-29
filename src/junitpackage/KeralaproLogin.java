package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaproLogin {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
	}
	
	@Test
	public void logincheck() throws Exception
	{
		
		//drop-box handling
		WebElement drop=driver.findElement(By.name("salecategory"));
		Select c=new Select(drop);
		c.selectByIndex(2);
		
		WebElement drop1=driver.findElement(By.xpath("//select[contains(@name,'saledistrict')]"));
		Select m=new Select(drop1);
		m.selectByValue("8");
		
		
		driver.findElement(By.name("sale_locality")).sendKeys("Elavoor");
		driver.findElement(By.name("sale_key")).sendKeys("near temple");
		
		WebElement bed=driver.findElement(By.name("sale_bed"));
		Select b=new Select(bed);
		b.selectByVisibleText("3");
		
		WebElement bath=driver.findElement(By.name("sale_bath"));
		Select ba=new Select(bath);
		ba.selectByVisibleText("1");
		
		WebElement price=driver.findElement(By.name("sprice"));
		Select pr=new Select(price);
		pr.selectByValue("1000000-5000000");
		
		driver.findElement(By.name("sale_owner")).click();
		Thread.sleep(30000);
		
		//login check
		driver.findElement(By.xpath("html/body/header/div[1]/div/a")).click();
		driver.findElement(By.name("ulogin")).sendKeys("simivincent@gmail.com");
		driver.findElement(By.name("upass")).sendKeys("simi@123");
		driver.findElement(By.id("sub_logbtn")).click();
		
		String purl="https://keralaproperty.in/";
		String url=driver.getCurrentUrl();
	
		if(purl!=url)
		{
			System.out.println("Suessfully login");
		}
		else
		{
			System.out.println("not login");
		}
		
		//title check
		String title=driver.getTitle();
		System.out.println("The title -  "+title);
		
		//lo_go check
		WebElement log=driver.findElement(By.xpath("//img[@alt='Kerala Property']"));
		if(log.isDisplayed())
		{
			System.out.println("logo is present in website");
		}
		else
		{
			System.out.println("logo not present");
		}
		
		//link count
		List <WebElement> countlink=driver.findElements(By.tagName("a"));
		int count=countlink.size();
		System.out.println("Total home page link count  "+count);
		
		
		//response-code check
		URI ob=new URI(purl);
		HttpURLConnection conn=(HttpURLConnection)ob.toURL().openConnection();
		int code=conn.getResponseCode();
		
		if(code==200)
		{
			System.out.println("Home page- "+purl+"Success link"+code);
		}
		else if(code==400)
		{
			System.out.println(purl+"broken link"+code);
		}
		else
		{
			System.out.println("invaild");
		}
	}
	
	@After
	public void last()
	{
		driver.close();
	}

}
 
	
