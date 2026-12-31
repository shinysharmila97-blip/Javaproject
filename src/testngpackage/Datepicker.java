package testngpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepicker {
	
	ChromeDriver driver;

	@BeforeTest
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void datepicker() throws Exception
	{
		Thread.sleep(5000);
		driver.findElement(By.id("datepicker1")).click();;
		
		while(true)
		{
			String month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			if(month.equals("March 2027"))
			{
				System.out.println("Month="+month);
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			}
		}
		List<WebElement> datelist=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement dateelement:datelist)
		{
			String date=dateelement.getText();
			if(date.equals("10"))
			{
				dateelement.click();
				break;
			}
		}
		
		}

}
