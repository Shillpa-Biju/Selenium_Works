package testNGpckg;

import org.junit.After;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm {
	@BeforeTest
	public void beforetestmethod()
	{
		System.out.println("@Before Test");
	}
	
	
	@BeforeMethod
	public void beforemethodmthd()
	{
		System.out.println("@Before Method");
	}
	
	
	@Test
	public void method1()
	{
		System.out.println("@Test method1");
	}
	
	
	@Test
	public void method2()
	{
		System.out.println("@Test method2");
	}
	
	
	@Test
	public void method3()
	{
		System.out.println("@Test method3");
	}
	
	@AfterMethod
	public void aftermethod()
	{
		System.out.println("@After method");
	}
	
	@AfterTest
	public void aftertestmethod()
	{
		System.out.println("@After test method");
	}
}
