package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swaglabspracticeqn {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement log=driver.findElement(By.xpath("//input[@id='user-name']"));
		log.sendKeys("anum_priya");
		
		WebElement pass=driver.findElement(By.xpath("//input[@id='password']"));
		pass.sendKeys("sappwk_afdgb");
		
		WebElement sigin=driver.findElement(By.xpath("//input[@name='login-button']"));
		sigin.click();
		
	}

}
