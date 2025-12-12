package junitpckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktitle {
	ChromeDriver driver;
	@Before
	public void setup()
	{
	  driver=new ChromeDriver();
	  driver.get("https://www.facebook.com/");
	  driver.manage().window().maximize();   //Browser window maximized
	}
	@Test
	public void title()
	{
		String expecttitle="Facebook – log in or sign up";
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		if(expecttitle.equals(actualtitle))
		{
			System.out.println("Successful");
		}
		else
		{
			System.out.println("UnSuccessful");
		}
	}
	
	@After
	public void teardown()
	{
		driver.quit(); //To close the browser after opening
		/* driver.close(); */
	}

}
