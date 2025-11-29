package testngpackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterPg {
	
	@Parameters("fullname")
	
	@Test
	public void namecheck(String fullname)
	{
		System.out.println("full name is "+fullname);
	}

}
