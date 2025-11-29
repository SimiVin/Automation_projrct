package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import org.junit.Test;

public class ResponseCode {
	
	String link="https:/www.facebook.com/";
	
	@Test
	public void recode() throws Exception
	{
		URI ob=new URI(link);
		HttpURLConnection conn=(HttpURLConnection)ob.toURL().openConnection();
		int code=conn.getResponseCode();
		if(code==200)
		{
			System.out.println("link is sucessfull");
		}
		else
		{
			System.out.println("broken link");
		}
	}

}
