package junitpckg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotpgm {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void screenshot() throws Exception
	{
	  File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(s,new File("C:\\Users\\Shilpa\\Desktop\\Selenium_Works\\Screenshots\\Screenshot.png"));
	  
	  WebElement e=driver.findElement(By.xpath("//button[@name='login']"));
	  File s1= e.getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(s1,new File("C:\\Users\\Shilpa\\Desktop\\Selenium_Works\\Screenshots\\LoginbuttonScreenshot.png"));
	  System.out.println("Login button screenshot saved successfully");
	}

}
