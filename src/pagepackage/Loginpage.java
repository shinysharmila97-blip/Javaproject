package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

	WebDriver driver;
	
	By kpusername=By.id("ulogin");
	By kppassword=By.id("upass");
	By loginbtn=By.id("sub_logbtn");
	
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void setvalues(String username,String password)
	{
		driver.findElement(kpusername).sendKeys(username);
		driver.findElement(kppassword).sendKeys(password);
		
	}
	public void loginbtnclick()
	{
		driver.findElement(loginbtn).click();
	}
}
