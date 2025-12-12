package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertboxhandling {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Shilpa/Documents/alert.html");
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
		WebElement notify=driver.findElement(By.xpath("//input[@value='Display alert box']"));
		notify.click();
	    Alert a=driver.switchTo().alert();
	    String p=a.getText();
	    System.out.println(p);
	    a.accept();
		
		WebElement name=driver.findElement(By.xpath("//input[@name='firstname']"));
		name.sendKeys("AnuPriya");
		
		WebElement last=driver.findElement(By.xpath("//input[@name='lastname']"));
		last.sendKeys("Santhosh");
		
		WebElement sub=driver.findElement(By.xpath("//input[@value='Submit']"));
		sub.click();
	
	}

}
