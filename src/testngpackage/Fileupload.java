package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Fileupload {
	ChromeDriver driver;

		@BeforeTest
		public void SetUp()
		{
			driver=new ChromeDriver();
			driver.get("https://demo.guru99.com/test/upload/");
			driver.manage().window().maximize();
			
		}
		
		@Test
		public void fileupload()
		{
			driver.findElement(By.id("uploadfile_0")).sendKeys("C:\\Users\\shiny\\Downloads\\Screenshot 2026-12-10 154549.png");
			driver.findElement(By.id("terms")).click();
			driver.findElement(By.id("submitbutton")).click();
		}

}
