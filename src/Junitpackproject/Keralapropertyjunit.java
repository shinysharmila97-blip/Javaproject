package Junitpackproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralapropertyjunit {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void logintest()
	{
		driver.findElement(By.id("ulogin")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("upass")).sendKeys("Shiny");
		driver.findElement(By.id("sub_logbtn")).click();
		
	}
	
	

}
