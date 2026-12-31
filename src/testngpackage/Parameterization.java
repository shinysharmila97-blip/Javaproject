package testngpackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterization {
	
	@Parameters({"v"})
	@Test
	public void test(String v)
	{
		System.out.println(v);
	}

}
