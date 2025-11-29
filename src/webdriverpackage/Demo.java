package webdriverpackage;

import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;

public class Demo {

	public static void main(String[] args) {
		
		//chromeDriver
		//edgeDriver
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.close();
		//driver.quit();
		}

}
