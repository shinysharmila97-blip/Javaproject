package testngpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Keralapropertywait {
	
ChromeDriver driver;
WebDriverWait wait;
	
	@BeforeTest
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login()
	{
		
		WebElement user=driver.findElement(By.id("ulogin"));
		user.sendKeys("shinysharmi2022@gmail.com");
		WebElement pass=driver.findElement(By.id("upass"));
		pass.sendKeys("pVZM1DA4bp@#KuJ1");
		WebElement login=driver.findElement(By.id("sub_logbtn"));
		login.click();
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("myhome"));
		String actualURL=driver.getCurrentUrl();
		String expectedurl="https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualURL, expectedurl);
		
		
				
	}
	

}
