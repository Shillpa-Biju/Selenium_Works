package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fbxpathpgm {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement mailid=driver.findElement(By.xpath("//input[@id='email']"));
		mailid.sendKeys("anu@gmail.com");
		
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("1234");
		
		WebElement log=driver.findElement(By.xpath("//button[@name='login']"));
		log.click();
	}

}
