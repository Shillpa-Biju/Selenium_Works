package junitpckg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecodepgmfb {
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
	  int count=li.size();
	  System.out.println("No of links:" +count);
	  
	  for(WebElement e:li)
	  {
		  String links=e.getDomAttribute("href");
		  verify(links);
	  }
	  
	 }

	private void verify(String links) {
		try
		{
			URI ob=new URI(links);
			URL c=ob.toURL();
			HttpURLConnection con=(HttpURLConnection)c.openConnection();
			int responsecode=con.getResponseCode();
			if( responsecode==200)
			{
				System.out.println("Success response code is 200-------" +links);
			}
			else if(responsecode==404)
			{
				System.out.println("Broken link response code is 404------" +links);
			}
			else
			{
				
				System.out.println("Invalid links-----" +links);
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		// TODO Auto-generated method stub
		
	}

}
