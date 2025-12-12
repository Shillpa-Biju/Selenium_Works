package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingpgm2 {
	ChromeDriver driver;
	
	
	@BeforeTest(alwaysRun=true)
	public void setup()
	{
		System.out.println("@Beforemethod");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
	}
	
	
	@Test(priority=1,groups="verify")
	public void verifymthd()
	{
		System.out.println("url validation");
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
	
	
	@Test(priority=2,groups="validation")
	public void titlevalidation()
	{
		System.out.println("title verification");
		String title=driver.getTitle();
		System.out.println(title);
	}
	
	
	@Test(priority=3,groups= {"logingrp","verify"})
	public void login()
	{
		System.out.println("login method");
		WebElement username=driver.findElement(By.xpath("//input[@id='email']"));
		username.sendKeys("abc@gmail.com");
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys("adfgb");
		WebElement log=driver.findElement(By.xpath("//button[@name='login']"));
		log.click();
	}
	
	@AfterTest(alwaysRun=true)
	public void teardown()
	{
		driver.quit();
	}

}
