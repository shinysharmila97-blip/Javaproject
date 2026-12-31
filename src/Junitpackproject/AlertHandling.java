package Junitpackproject;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {

	ChromeDriver driver;
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/shiny/Desktop/luminar%20testing%20course/alertbox.html");
	}
	@Test
	public void linkcount()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		System.out.println(alerttext);
		a.accept();
		//a.dismiss();To dismiss alert
		driver.findElement(By.name("firstname")).sendKeys("Arya");
		driver.findElement(By.name("lastname")).sendKeys("R");
		
		}
		
		
	}


