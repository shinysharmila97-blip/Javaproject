package testngpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionshover {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void mousehovering()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//implicit wait
		Actions act=new Actions(driver);
		WebElement hover=driver.findElement(By.xpath("//span[normalize-space()='Electronics']"));
		act.moveToElement(hover).perform();
		WebElement clickbtn=driver.findElement(By.xpath("//a[normalize-space()='Computers, tablets and network hardware']"));
		clickbtn.click();
		
	}

}
