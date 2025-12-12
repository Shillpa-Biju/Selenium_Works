package testNGpckg;

import org.testng.annotations.Test;

public class Dependonmethods {
	/*
	 * @Test(enabled=false) public void reg() { System.out.println("Reg method"); }
	 */
	
	@Test
	public void reg()
	{
		System.out.println("Reg method");
	}
	
	
	@Test(dependsOnMethods="reg")
	public void log()
	{
		System.out.println("Log method");
	}
	
	@Test(dependsOnMethods= {"reg","log"})
	public void home()
	{
		System.out.println("Home method");
	}

}
