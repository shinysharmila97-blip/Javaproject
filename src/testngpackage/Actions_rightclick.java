package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Actions_rightclick {
	ChromeDriver driver;
	Actions act;
	
	
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	@Test(priority=1)
	public void rightclickbtn() throws Exception
	{
		act=new Actions(driver);
		WebElement right=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		act.contextClick(right).perform();
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
		edit.click();
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		 
		
	}
	@Test(priority=2)
	public void doubleclickbtn()
	{
		act=new Actions(driver);
		WebElement dclick=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(dclick).perform();
		driver.switchTo().alert().accept();
	}
}
