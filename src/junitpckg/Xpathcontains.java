package junitpckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathcontains {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement mailid=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		mailid.sendKeys("abc@gmail.com");
		
		WebElement signin =driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
		String text=signin.getText();
		System.out.println(text);
		
		
		String link=signin.getDomAttribute("href");
		System.out.println(link);
		
		String titleattribute=signin.getDomAttribute("title");
		System.out.println(titleattribute);
		
		
		
		
	}
	
	@After
	public void clsw()
	{
		driver.quit();
	}
	

}
