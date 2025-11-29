package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParaHerbel {

	ChromeDriver driver;
		
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		
	}
	
	@Parameters({"emailid","passw"})
	@Test
	public void herbal(String emailid,String passw) throws Exception
	{
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		driver.findElement(By.xpath("//a[@title='My Account']/span")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys(emailid);
		
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys(passw);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a"))).click();
	}
}
