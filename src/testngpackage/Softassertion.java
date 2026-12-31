package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softassertion {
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
		
	    SoftAssert soft=new SoftAssert();
		String actualtitle=driver.getTitle();
		String expectitle="Keralaproperty";
		soft.assertEquals(actualtitle, expectitle,"Title mismatched");
		WebElement button=driver.findElement(By.id("sub_logbtn"));
		String btn=button.getAttribute("value");
		soft.assertEquals(btn, "Login");
		System.out.println("end");
		soft.assertAll();
	}
	
	@Test
	public void buttonenable()
	{
		WebElement button=driver.findElement(By.id("sub_logbtn"));
		Assert.assertTrue(button.isEnabled());//validation methods
	}
	
		
		
		
}
