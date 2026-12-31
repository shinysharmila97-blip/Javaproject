package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Actionscopypaste {
	ChromeDriver driver;
	Actions act;
	
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void copypaste()
	{
		act=new Actions(driver);
		WebElement fullname = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		fullname.sendKeys("Shiny");
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);//copy
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		//paste
		WebElement mail=driver.findElement(By.xpath("//*[contains(@id,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
				
		
		
		
		
	}

}
