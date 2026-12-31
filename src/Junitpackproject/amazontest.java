package Junitpackproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazontest {

	ChromeDriver driver;
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	
		
		
	}
	@Test
	public void testamazon() throws Exception
	{
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Phones");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[7]/div/a")).click();//bestsellers
		driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();//hellosigin 
		driver.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("shi@gmail.com");//enter email
		driver.findElement(By.xpath("//span[@id='continue']/span/input")).click();//click continue
		driver.navigate().back();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[@id='nav-cart']/div[1]")).click();
		driver.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
		
		
		
		
				
	
				
		
		
	}
}
