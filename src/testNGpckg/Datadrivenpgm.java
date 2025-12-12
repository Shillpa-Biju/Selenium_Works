package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadrivenpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement uname=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		uname.sendKeys("student");
		
		WebElement passw=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		passw.sendKeys("Password123");
		
		WebElement subbutton=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		subbutton.click();
		
		String expectedurl="https://practicetestautomation.com/logged-in-succes/";
		String actualurl=driver.getCurrentUrl();
		
		/*
		 * if(expectedurl.equals(actualurl)) { System.out.println("Login Successful"); }
		 * else { System.out.println("Login failed"); }
		 */
		
		Assert.assertEquals(expectedurl,actualurl); //another method for comparison
		System.out.println("Login success");
	}
	
	

}
