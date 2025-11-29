package testngpackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IndainCoffPg {
	
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.indiancoffeehouse.com/");
	}

	@Test
	public void coffeehouse() throws IOException
	{
		WebElement logo=driver.findElement(By.xpath("//div[@class='brand']/a/img"));
		if(logo.isDisplayed())
			{
			System.out.println("logo is present");
			}
		else
			{
			System.out.println("logo not present");
			}
		
	}
	
	@Test
	public void screenshots() throws IOException{
		
		File Homepage=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(Homepage,new File("C:\\Users\\simi vincent\\Pictures\\Screenshots\\Homepageshot.png"));
		
		WebElement logo=driver.findElement(By.xpath("//div[@class='brand']/a/img"));
		File webshot=logo.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(webshot, new File("./screenshort/logoshot.png"));
	}
	
	@Test
	public void assertation() 
	
	{
		
		String extitle="Indian coffee house";
		String acttext=driver.getTitle();
		Assert.assertEquals(extitle,acttext);
		
	}
		
	@Test
	public void contact() 
	
	{
		
		driver.findElement(By.xpath("//ul[@class='nav-list']/li[2]/a")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@class='navbar-dropdown']/li[1]/a"))).click();
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		driver.findElement(By.xpath("//a[@style='color:#000;'][7]/li")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Ravi V");
		driver.findElement(By.xpath("//input[@placeholder='Phone']")).sendKeys("9856124535");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("raviv@gmail.com");
		driver.findElement(By.xpath("//textarea[@cols='30']")).sendKeys("Good shop");
		driver.findElement(By.xpath("//button[@class='ylw-but1 mt-5']")).click();
		
		
	}
	
	@AfterTest
	public void last()
	{
		driver.quit();
	}

}
