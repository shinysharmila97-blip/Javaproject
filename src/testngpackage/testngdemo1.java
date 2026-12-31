package testngpackage;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngdemo1 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		
		
	}
	@BeforeMethod//before all test annotation
	public void Urlloading()
	{
		driver.get("https://www.google.com/");
	}
	@Test(priority=1)
	public void titleverification()
	{
		String title=driver.getTitle();
		if(title.equals("Google"))
		{
			System.out.println("pass");
			
		}
		else
		{
			System.out.println("Fail");
		}
		
		
	}
	@Test(priority=2,dependsOnMethods="titleverification",invocationCount=3)//enabled=false,these all gn only in @Test
	public void textverification()
	{
		String src=driver.getPageSource();
		if(src.contains("Gmail"))
		{
			System.out.println("present");
		}
		else
		{
			System.out.println("Not present");
		}
		
	}
	
	@AfterMethod//after each test
	public void aftermethod()
	{
		System.out.println("report");
		
	}
	
	@AfterTest//last after all test
	public void teardown()
	{
	driver.quit();
	}
}
