package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KPHomepage {
	
	WebDriver driver;
	By textver=By.xpath("/html/body/div[3]/div/div/div[2]/div[1]/div[1]/h2");
	
	public KPHomepage(WebDriver driver)
	{
		this.driver=driver;
	}
	public String textverification()
	{
		return driver.findElement(textver).getText();
		
	}
	
	public String titleverification()
	{
		return driver.getTitle();
	}

}
