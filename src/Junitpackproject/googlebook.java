package Junitpackproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class googlebook {
	

		ChromeDriver driver;
		@BeforeEach
		public void setup()
		{
			driver=new ChromeDriver();
			driver.get("https://www.google.com/");
		}
		@Test
		public void test()
		{
			driver.findElement(By.xpath("//*[contains(@name,'q')]")).sendKeys("books",Keys.ENTER);
			//driver.findElement(By.name("btnk")).click();
		}
			
		}
		
