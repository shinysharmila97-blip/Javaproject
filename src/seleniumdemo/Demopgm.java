package seleniumdemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demopgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();//launch browser
		driver.get("https://www.google.com");//url loading
		
		String act_title=driver.getTitle();
		String expect_title="Google";
		if(act_title.equalsIgnoreCase(expect_title))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		driver.quit();//to close browser
;
		
		

	}

}
