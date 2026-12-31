package testngpackage;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class keralaprop_titleverification_hardassertion {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
		
	}
	@Test
	public void getthetitle()
	{
		String actualtitle=driver.getTitle();
		String expectitle="Post your Property - Login | Keralaproperty";
		Assert.assertEquals(actualtitle, expectitle,"Title mismatched");
		System.out.println("end");
	}
	@Test
	public void buttontext()
	{
		WebElement button=driver.findElement(By.id("sub_logbtn"));
		String btn=button.getAttribute("value");
		Assert.assertEquals(btn, "Login");
		
		
	}
	
	@Test
	public void textverification()
	{
		String text=driver.getPageSource();
		Assert.assertEquals(text, "User");
		
		
		
	}

}
