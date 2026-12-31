package testngpackage;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testingproject1_Rishiherbal {
	ChromeDriver driver;
	@BeforeClass
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		
	}
	@Test(priority=1)
	public void pagetitle()
	{
		String title=driver.getTitle();
		String expectedtitle="Herbal Products | Rishi Herbal India";
		System.out.println(expectedtitle);
		Assert.assertEquals(title, expectedtitle,"Title mismatched");
		System.out.println("end");
	}
	@Test(priority=2)
	public void health()
	{
		driver.findElement(By.xpath("//div[@id='menu']/ul/li[2]/a")).click();
		WebElement dropdown=driver.findElement(By.id("input-sort"));
		Select order=new Select(dropdown);
		order.selectByValue("alphabet-desc");
		
		
	}
	@Test(priority=3)
	public void textverify()
	{
		String text=driver.getPageSource();
		Assert.assertTrue(text.contains("HEALTH"),"Text not present");
		System.out.println("Health text is present-textverified");
	}
	
	
	
	

}
