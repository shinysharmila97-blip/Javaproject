package testpackage;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.Baseclass;

public class Logintest extends Baseclass{
	
	WebDriverWait wait;
	
	@Test
	public void logintest()
	{
		lo.setvalues("shinysharmi2022@gmail.com", "pVZM1DA4bp@#KuJ1");
		lo.loginbtnclick();
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("myhome"));
		String actualurl=driver.getCurrentUrl();
		String expectedurl="https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualurl, expectedurl,"Login failed");
		System.out.println("Login successful");
		
	}
	
	

}
