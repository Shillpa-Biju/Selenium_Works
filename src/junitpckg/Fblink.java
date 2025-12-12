package junitpckg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fblink {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void login()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		
		 if(linkcount==30)
		   {
			   System.out.println("True");
		   }
		   else
		   {
			   System.out.println("False");
		   }
		 
		 for(WebElement e:li)
		 {
			 String links=e.getDomAttribute("href");
			 String linkname=e.getText();
			 System.out.println(links+ "-----"+ linkname);
		 }
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}

}
