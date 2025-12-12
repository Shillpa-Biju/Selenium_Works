package junitpckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Textverifypgqn {
	ChromeDriver driver;
	 @Before
	 public void setup()
	 {
		 driver=new ChromeDriver();
		 driver.get("https://www.google.com/");
	 }
	 @Test
	 public void verifypg()
	 {
		 String src=driver.getPageSource();
		 if(src.contains("google"))
		 {
			 System.out.println("Success");
		 }
		 else
		 {
			 System.out.println("Fail");
		 }
		 
	 }
	 @After
	 public void cltest()
	 {
		 driver.quit();
	 }


}
