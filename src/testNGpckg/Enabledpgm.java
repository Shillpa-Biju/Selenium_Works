package testNGpckg;

import org.testng.annotations.Test;

public class Enabledpgm {
	@Test(priority=2)
	public void abc()
	{
		System.out.println("abc method");
	}
	
	@Test(priority=1)
	public void xyz()
	{
		System.out.println("xyz method");
	}
	
	@Test(priority=3,enabled=false)  //it will not printed it enables as false
	public void lmn()
	{
		System.out.println("lmn method");
	}
	
	/*
	 * @Test(priority=2) //same priority giving repeatedly it will work on the
	 * alphabetic order in this way we can't give public void dlgb() {
	 * System.out.println("dlgb method"); }
	 */
	@Test(priority=4,invocationCount=3) //to continuously executed 3 times
	public void efgh()
	{
		System.out.println("efgh method");
	}

}
