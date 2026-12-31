package seleniumdemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class Textverif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		String a=driver.getPageSource();
		
		if(a.contains("Gmail"))
		{
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("Text not present");
		}
		driver.quit();

	}

}
