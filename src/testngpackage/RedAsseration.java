package testngpackage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RedAsseration {
	
ChromeDriver driver;
	
@BeforeTest
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}

	@Test
	public void asserationRed()
	{
		WebElement li=driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		String buttontitle=li.getAttribute("value");
		String exptitle="Check availability";
		Assert.assertEquals(exptitle,buttontitle);
		
	}

}
