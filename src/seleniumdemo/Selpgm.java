package seleniumdemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class Selpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://student.luminartechnolab.com/");
		driver.quit();

	}

}
