package testngpackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utils_package.Excelutils;

public class Datadriventesting {
   WebDriver driver;
	
	@BeforeMethod
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
	}
	
	@DataProvider(name="loginData")
	public Object[][] getdata() throws Exception
	{
		String path="C:\\Users\\shiny\\Desktop\\luminar testing course\\datadriven_testing1.xlsx";
		return Excelutils.getCellData(path, "Sheet1");
	}
	
	@Test(dataProvider="loginData")
	public void logintest(String username,String password)
	{
		driver.findElement(By.id("ulogin")).clear();;
		driver.findElement(By.id("ulogin")).sendKeys(username);
		driver.findElement(By.id("upass")).clear();
		driver.findElement(By.id("upass")).sendKeys(password);
		driver.findElement(By.id("sub_logbtn")).click();
		
		System.out.println("Executed for"+username);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("myhome"));
		
	}

}
