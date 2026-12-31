package Junitpackproject;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	ChromeDriver driver;
	@BeforeEach
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/shiny/Desktop/luminar%20testing%20course/alertbox.html");
	}
	
	@Test
	public void screenshot() throws IOException
	{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("./Screenshot/Pagescrnsht.png"));
		WebElement button =driver.findElement(By.xpath("/html/body/input[1]"));
		File btn=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(btn,new File("./Screenshot/button.png"));
		
	}

}
