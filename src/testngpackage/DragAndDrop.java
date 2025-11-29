package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDrop {

ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	}

	@Test
	public void drop()
	{
		WebElement bank=driver.findElement(By.xpath("//li[@id='credit2']/a"));
		WebElement bank5=driver.findElement(By.xpath("//li[@data-id='2']/a"));
		WebElement sales=driver.findElement(By.xpath("//li[@id='credit1']/a"));
		WebElement sales5=driver.findElement(By.xpath("//div[@id='products']/div/ul/li[4]/a"));
		WebElement bankacco=driver.findElement(By.xpath("//ol[@id='bank']/li"));
		WebElement bank5amo=driver.findElement(By.xpath("//ol[@id='amt7']/li"));
		WebElement salesacco=driver.findElement(By.xpath("//ol[@id='loan']/li"));
		WebElement sales5amo=driver.findElement(By.xpath("//ol[@id='amt8']/li"));
		Actions act=new Actions(driver);
		act.dragAndDrop(bank, bankacco).perform();
		act.dragAndDrop(bank5, bank5amo).perform();
		act.dragAndDrop(sales, salesacco).perform();
		act.dragAndDrop(sales5, sales5amo).perform();
		WebElement perfect=driver.findElement(By.xpath("//div[@id='equal']/a"));
		String pertext=perfect.getText();
		System.out.println(pertext);
		
	}
	@AfterTest
	public void last()
	{
		driver.quit();	
	}
}
