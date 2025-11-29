package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedifRelxpath {
	
       ChromeDriver driver;
       
       @Before
       public void setup()
       {
    	   driver=new ChromeDriver();
    	   driver.get("https://www.facebook.com/");
       }
       
       @Test
       public void checkrelative()
       {
    	   driver.findElement(By.xpath("//input[@name='email']")).sendKeys("simi");
    	   driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("simi123");
    	   driver.findElement(By.xpath("//button[@name='login']")).click();
       }
}