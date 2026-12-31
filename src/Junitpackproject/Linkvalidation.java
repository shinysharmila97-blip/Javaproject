package Junitpackproject;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkvalidation {
	
	ChromeDriver driver;
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void linkcount()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));//to store the webelements in a list,save all the a links.
		System.out.println("Total number of links="+li.size());
		for(WebElement ele:li) {
			String link=ele.getAttribute("href");
			verify(link);
			//String text=ele.getText();
			//System.out.println(link+"------"+text);
		}
		
		
	}
	private void verify(String link) {
		// TODO Auto-generated method stub
		try {
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println(link);
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println(link);
			}
			else
			{
				System.out.println("Other response codes");
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}

}
