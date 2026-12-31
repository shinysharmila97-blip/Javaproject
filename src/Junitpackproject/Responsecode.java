package Junitpackproject;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.jupiter.api.Test;

public class Responsecode {
	String link="https://www.google.com/";
	
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200)
		{
			System.out.println("Successful link-response code is 200");
		}
		else
		{
			System.out.println("Other response code"+code);
			
		}
		
		
	}
	

}
