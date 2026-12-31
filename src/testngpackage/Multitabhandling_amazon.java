package testngpackage;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Multitabhandling_amazon {

	WebDriver driver;
	@BeforeTest
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void amazon() throws Exception
	{
		Thread.sleep(2000);
		String firstwindow=driver.getWindowHandle();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Phones");
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		driver.findElement(By.xpath("//h2[@class='a-size-medium a-spacing-none a-color-base a-text-normal']//span[contains(text(),'iPhone 18 Pro Max (512 GB) - Burgundy')]")).click();
		Set<String>windowdetails=driver.getWindowHandles();
		for(String tab:windowdetails)
		{
			if(!tab.equalsIgnoreCase(firstwindow))
			{
				
				driver.switchTo().window(tab);
				Thread.sleep(2000);
				driver.findElement(By.xpath("//html[1]/body[1]/div[1]/div[1]/div[1]/div[10]/div[10]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/form[1]/div[1]/div[1]/div[17]/div[1]/span[1]/span[1]/span[1]/input[1]")).click();
				driver.close();
			}
				
		}
		driver.switchTo().window(firstwindow);
	}
		
		@Test
		public void scrolldown()
		{
		JavascriptExecutor scroll=(JavascriptExecutor)driver;
		scroll.executeScript("window.scrollTo(0, document.body.scrollHeight");
		driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[7]/ul/li[6]/a"));
		
		
	}
	}
