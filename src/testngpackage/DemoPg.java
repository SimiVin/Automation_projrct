package testngpackage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoPg {
	
	@BeforeTest
	public void setup()
	{
		System.out.println("browser opening");
	}
	
	@BeforeMethod 
	public void urlopen()
	{
		System.out.println("url open");
	}
	
	@Test (priority = 1,invocationCount  = 3)
	public void test1()
	{
		System.out.println("1st test");
	}
	
	@Test (priority = 3 ,enabled = true,groups="sanity")
	public void test2()
	{
		System.out.println("2st test");
	}
	
	@Test(priority = 2 ,dependsOnMethods ="test2")
	public void test3()
	{
		System.out.println("3st test");
	}
	
	@Test(groups="smoke")
	public void test4()
	{
		System.out.println("4st test");
	}
	
	@Test(groups="sanity")
	public void test5()
	{
		System.out.println("5st test");
	}
	
	@AfterMethod
	public void aftermethodtest()
	{
		System.out.println("report generation");
	}
	
	@AfterTest
	public void lasttest()
	{
		System.out.println("brower close");
	}

}


