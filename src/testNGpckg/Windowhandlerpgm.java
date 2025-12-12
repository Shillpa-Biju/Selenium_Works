package testNGpckg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandlerpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title of google:"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		System.out.println("Title:"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		System.out.println("Title:" + driver.getTitle());
		
		ArrayList<String> windowdetails=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.switchTo().window(parentwindow);
	}
	
	@AfterTest
	public void tearout()
	{
		driver.quit();
	}

}
