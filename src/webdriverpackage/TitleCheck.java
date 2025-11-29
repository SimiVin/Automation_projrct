package webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;


public class TitleCheck {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		String exttitle="Google";
		String actualtitle=driver.getTitle();
		
		if(exttitle.equals(actualtitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
