package basepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepackage.KPHomepage;
import pagepackage.Loginpage;

public class Baseclass {
	
	public static WebDriver driver;
	public Loginpage lo;
	public KPHomepage home;
	
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
		
	}
	
	@BeforeMethod
	public void beforemethod()
	{
		
		lo=new Loginpage(driver);
		home=new KPHomepage(driver);
	}

}
