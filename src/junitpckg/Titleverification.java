package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Titleverification {
	ChromeDriver driver;  //globally declared used anywhere in the code
	@Before
	public void setup()
	{
	    driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
	}

	 @Test 
	public void title()
	{
		String expecttitle="Google";
		String actualtitle=driver.getTitle();
		if(expecttitle.equals(actualtitle))
		{
			System.out.println("Successful");
		}
		else
		{
			System.out.println("Unsuccessful");
		}
	}

}
