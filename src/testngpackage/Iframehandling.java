package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Iframehandling {
	
	WebDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
	}
	@Test
	public void frame() throws Exception
	{
		Thread.sleep(3000);
		driver.switchTo().frame("SingleFrame");
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("hello");
	}

}
