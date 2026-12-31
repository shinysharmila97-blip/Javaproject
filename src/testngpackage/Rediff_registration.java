package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Rediff_registration {
	ChromeDriver driver;

	@BeforeTest
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void logo()
	
	{
		boolean log=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img")).isDisplayed();
		Assert.assertTrue(log);
	}
	
	@Test
	public void radiobtn()
	{
		boolean radio=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input")).isSelected();
		if (!radio)
		{
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input")).click();
			
		}
	}
	@Test
	public void createactbtn()
    {
		boolean button1=driver.findElement(By.id("Register")).isEnabled();
		Assert.assertTrue(button1, "Button disabled");	
		
		
	}
	@Test
	public void gettingtext()
	{
		WebElement text=driver.findElement(By.id("Register"));
		String actual_text=text.getAttribute("value");
		String expected_text="Create my account";
		Assert.assertEquals(actual_text, expected_text,"Title mismatched");
		
		
	}
		
	}
		

	
	
	

