package testpackage;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepackage.Baseclass;

public class KPhometest  extends Baseclass{
	
	WebDriverWait wait;
	
	
	@Test
	public void textverifi()
	{
		String text=home.textverification();
		Assert.assertEquals(text,"My Properties","Text mismatch");
		
	}
	@Test	
	public void titleverifi()
	{
		String actualtitle=home.titleverification();
		Assert.assertEquals(actualtitle, "kerala","Login failed");
		System.out.println("Login successful");
		
	}

}
