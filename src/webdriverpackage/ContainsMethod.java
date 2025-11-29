package webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;


public class ContainsMethod {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String page=driver.getPageSource();
		if(page.contains("Gmail"))
		{
			System.out.println("test pass");
		}
		else
		{
			System.out.println("test fail");
		}

	}

}
