package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsfblogin {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
	  // driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys("abc@gmail.com");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("1234");
		
		WebElement log=driver.findElement(By.name("login"));
		log.click();
	}
	

}
