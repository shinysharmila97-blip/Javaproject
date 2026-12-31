package testngpackage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngdemo {
	
	@BeforeTest//before all test- in every class give beforetest
	public void setUp()
	{
		System.out.println("Open browser");
		
	}
	@BeforeMethod//before all test annotation
	public void Urlloading()
	{
		System.out.println("Open application");
	}
	@Test
	public void test1()
	{
		System.out.println("Test1");
		
	}
	@Test
	public void test2()
	{
		System.out.println("Test2");
		
	}
	@Test
	public void test3()
	{
		System.out.println("Test3");
		
	}
	@Test
	public void test4()
	{
		System.out.println("Test4");
		
	}
	@AfterMethod//after each test
	public void aftermethod()
	{
		System.out.println("report");
		
	}
	
	@AfterTest//last after all test
	public void teardown()
	{
		System.out.println("Browser close");
	}
	
}
