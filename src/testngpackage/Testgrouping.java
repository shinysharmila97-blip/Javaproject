package testngpackage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testgrouping {
	@BeforeTest(alwaysRun=true)
	public void setUp()
	{
		System.out.println("Open browser");
		
	}
	@BeforeMethod(alwaysRun=true)
	public void Urlloading()
	{
		System.out.println("Open application");
	}
	@Test(groups= {"smoke","regression"})
	public void test1()
	{
		System.out.println("Test1");
		
	}
	@Test(groups= {"sanity","smoke"})
	public void test2()
	{
		System.out.println("Test2");
		
	}
	@Test(groups= {"regression"})
	public void test3()
	{
		System.out.println("Test3");
		
	}
	@Test(groups= {"smoke"}) 
	public void test4()
	{
		System.out.println("Test4");
		
	}@Test(groups= {"sanity"})
	public void test5()
	{
		System.out.println("Test5");
		
	}
	

}
