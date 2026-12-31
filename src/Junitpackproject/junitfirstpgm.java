package Junitpackproject;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class junitfirstpgm {
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	@Test
	public void titleverification()
	{
		String title=driver.getTitle();
		if(title.equals("Google"))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
		}
	@Test
	public void textverification()
	{
		String src=driver.getPageSource();
		if(src.contains("Gmail"))
		{
			System.out.println("text is present");
			
		}
		else
		{
			System.out.println("text is absent");
		}
	}
	
	@AfterEach
	public void teardown()
	{

		driver.quit();
	}
	

}