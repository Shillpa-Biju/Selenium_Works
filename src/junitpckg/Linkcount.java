package junitpckg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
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
		WebElement forgotpass=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
	    String link=forgotpass.getDomAttribute("href");
	    System.out.println(link);
	    
	   List<WebElement> li=driver.findElements(By.tagName("a")); //to find all links in tag name a
	   int linkcount=li.size();
	   System.out.println(linkcount);
	   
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
		   System.out.println(links+"-----"+linkname);
	   }
	}
	
	
	}



