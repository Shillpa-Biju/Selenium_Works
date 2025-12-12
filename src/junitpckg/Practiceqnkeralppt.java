package junitpckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practiceqnkeralppt {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");
	}
	
	@Test
	public void login()
	{
		WebElement user=driver.findElement(By.name("username"));
		user.sendKeys("anu@123");
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("Anu@67");
		
		WebElement log=driver.findElement(By.name("login"));
		log.click();
		
	}
	
	/*
	 * @After public void logout() { driver.close(); }
	 */
	
	
	

}
