package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Keralaprop_grouping {
	
	ChromeDriver driver;
	
	@BeforeTest
    public void setUp()
	{
		driver=new ChromeDriver();
		
		
	}
	@BeforeMethod
	public void Urlloading()
	{	
		driver.get("https://keralaproperty.in/member/login/");
	}

	@Parameters({"Username","Password"})
	@Test
	public void test(String Username,String Password)
	{
		driver.findElement(By.id("ulogin")).sendKeys(Username);;
		driver.findElement(By.id("upass")).sendKeys(Password);
		driver.findElement(By.id("sub_logbtn")).click();
		driver.close();
	}

}
