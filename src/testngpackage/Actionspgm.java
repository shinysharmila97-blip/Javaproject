package testngpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionspgm {
	
	ChromeDriver driver;
	Actions act;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();
	}
	@Test(priority=1)
	public void dragdropmethod() throws Exception
	{
		act=new Actions(driver);
		WebElement drag=driver.findElement(By.id("draggable"));
		WebElement drop=driver.findElement(By.id("droppable"));
		act.dragAndDrop(drag,drop).perform();;
		System.out.println("done");
		Thread.sleep(2000);
				
		}
	@Test(priority=2)
	public void doubleclickmethod() throws Exception
	{
		act=new Actions(driver);
		WebElement douclick=driver.findElement(By.id("double-click"));
		act.doubleClick(douclick).perform();
		Thread.sleep(2000);
		
	}
	@Test(priority=3)
	public void hovermethod() throws Exception
	{
		act=new Actions(driver);
		WebElement hovering=driver.findElement(By.xpath("//div[@id='div-hover']/div/button[1]"));
		act.moveToElement(hovering).perform();
		WebElement link=driver.findElement(By.xpath("//div[@id='div-hover']/div[1]/div/a[1]"));
		link.click();
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
	}
	
	@Test(priority=4)
	public void clickholdmethod() throws Exception
	{
		act=new Actions(driver);
		WebElement hold=driver.findElement(By.id("click-box"));
		act.clickAndHold(hold).perform();;
		Thread.sleep(2000);
	}
	
	
	

}
