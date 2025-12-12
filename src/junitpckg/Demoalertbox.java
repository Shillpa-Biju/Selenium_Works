package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoalertbox {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}
	@Test
	public void login() throws InterruptedException
	{
		WebElement ak=driver.findElement(By.xpath("//a[@href='#OKTab']"));
		ak.click();
		WebElement kk=driver.findElement(By.xpath("//button[@onclick='alertbox()']"));
		kk.click();
		Alert a=driver.switchTo().alert();//switch to alert box
		a.accept(); //to accept alert
		Thread.sleep(2000);
		
		
	  WebElement kc=driver.findElement(By.xpath("//a[@href='#CancelTab']")); 
	  kc.click();
	  WebElement cc=driver.findElement(By.xpath("//button[@onclick='confirmbox()']"));
	  cc.click();
	  Alert b=driver.switchTo().alert();
	  b.dismiss(); //to cancel alert
	  Thread.sleep(2000);
	  
	  
	  WebElement tb=driver.findElement(By.xpath("//a[@href='#Textbox']"));
	  tb.click();
	  WebElement bp=driver.findElement(By.xpath("//button[@onclick='promptbox()']"));
	  bp.click();
	  Alert c=driver.switchTo().alert();
	  Thread.sleep(2000);
	  c.sendKeys("Practice"); //to enter the data in input field using sendKeys
	  c.accept();
	  Thread.sleep(2000);
	  
	  
	  
	 
	}

}
