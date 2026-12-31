package Junitpackproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Redifff_dropdown {
	ChromeDriver driver;
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void dropdown()
	{
		WebElement dayelement=driver.findElement(By.xpath("//select[@class='day']"));
		Select day=new Select(dayelement);
		day.selectByValue("09");
		WebElement monthele=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select month=new Select(monthele);
		month.selectByIndex(7);
		WebElement yearele=driver.findElement(By.xpath("//select[@class='year']"));
		Select year=new Select(yearele);
		year.selectByVisibleText("1997"); 
		
	}
	
}
